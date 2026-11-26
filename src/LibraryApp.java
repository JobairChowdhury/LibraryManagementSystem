import java.util.Scanner;

/**
 * LibraryApp.java
 * Main class - shows the menu, reads what the user types and calls the
 * right method in Library. Run this file to start the program.
 */
public class LibraryApp {

    private static Scanner input = new Scanner(System.in);
    private static Library library = new Library("City Community Library");

    public static void main(String[] args) {
        loadSampleData();   // so the program isn't empty the first time you run it

        System.out.println("========================================");
        System.out.println("   WELCOME TO CITY COMMUNITY LIBRARY");
        System.out.println("========================================");

        int choice;
        do {
            printMenu();
            choice = readInt("Enter your choice: ");
            System.out.println();

            switch (choice) {
                case 1:
                    addNewItem();
                    break;
                case 2:
                    library.listAllItems();
                    break;
                case 3:
                    String keyword = readText("Enter a title keyword: ");
                    library.searchByTitle(keyword);
                    break;
                case 4:
                    addNewMember();
                    break;
                case 5:
                    library.listAllMembers();
                    break;
                case 6:
                    library.borrowItem(readText("Member ID: "), readText("Item ID: "));
                    break;
                case 7:
                    String memberId = readText("Member ID: ");
                    String itemId = readText("Item ID: ");
                    int days = readInt("How many days was it kept? ");
                    library.returnItem(memberId, itemId, days);
                    break;
                case 8:
                    library.showStatistics();
                    break;
                case 0:
                    System.out.println("Thanks for using the system. Goodbye!");
                    break;
                default:
                    System.out.println("  Invalid option, please pick 0-8.");
            }
        } while (choice != 0);

        input.close();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("---------------- MAIN MENU ----------------");
        System.out.println(" 1. Add new item");
        System.out.println(" 2. View all items");
        System.out.println(" 3. Search item by title");
        System.out.println(" 4. Register new member");
        System.out.println(" 5. View all members");
        System.out.println(" 6. Borrow an item");
        System.out.println(" 7. Return an item");
        System.out.println(" 8. Library statistics");
        System.out.println(" 0. Exit");
        System.out.println("-------------------------------------------");
    }

    // asks which kind of item to create, then collects the details
    private static void addNewItem() {
        System.out.println("What type of item?  1) Book  2) Magazine  3) DVD");
        int type = readInt("Type: ");

        if (type < 1 || type > 3) {
            System.out.println("  Invalid type, going back to the menu.");
            return;
        }

        String id = readText("Item ID: ");
        String title = readText("Title: ");
        int year = readInt("Year: ");

        // superclass reference holding a subclass object
        LibraryItem newItem;

        switch (type) {
            case 1:
                String author = readText("Author: ");
                String isbn = readText("ISBN: ");
                int pages = readInt("Pages: ");
                newItem = new Book(id, title, year, author, isbn, pages);
                break;
            case 2:
                int issue = readInt("Issue number: ");
                String publisher = readText("Publisher: ");
                newItem = new Magazine(id, title, year, issue, publisher);
                break;
            default:
                String director = readText("Director: ");
                int minutes = readInt("Duration (minutes): ");
                newItem = new DVD(id, title, year, director, minutes);
                break;
        }

        if (library.addItem(newItem)) {
            System.out.println("  " + newItem.getItemType() + " added successfully!");
            newItem.displayInfo();
        }
    }

    private static void addNewMember() {
        String id = readText("Member ID: ");
        String name = readText("Full name: ");
        String email = readText("Email: ");

        Member m = new Member(id, name, email);
        if (library.addMember(m)) {
            System.out.println("  Member registered successfully!");
        }
    }

    // ---------- input helpers ----------

    // keeps asking until the user actually types a number
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = input.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("  Please enter a whole number.");
            }
        }
    }

    // keeps asking until the user types something that isn't blank
    private static String readText(String prompt) {
        String line;
        do {
            System.out.print(prompt);
            line = input.nextLine().trim();
        } while (line.isEmpty());
        return line;
    }

    // a few items and members to start with
    private static void loadSampleData() {
        library.addItem(new Book("B001", "Clean Code", 2008,
                "Robert C. Martin", "978-0132350884", 464));
        library.addItem(new Book("B002", "Head First Java", 2005,
                "Kathy Sierra & Bert Bates", "978-0596009205", 688));
        library.addItem(new Magazine("M001", "National Geographic", 2024,
                112, "National Geographic Society"));
        library.addItem(new DVD("D001", "The Social Network", 2010,
                "David Fincher", 120));

        library.addMember(new Member("U001", "Aisyah Rahman", "aisyah@mail.com"));
        library.addMember(new Member("U002", "Daniel Tan", "daniel.tan@mail.com"));
    }
}

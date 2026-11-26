import java.util.ArrayList;

/**
 * Member.java
 * A library member. Each member can borrow up to MAX_ITEMS items at a time.
 */
public class Member {

    private static final int MAX_ITEMS = 3;

    private String memberId;
    private String name;
    private String email;
    private ArrayList<LibraryItem> borrowedItems;
    private double totalFines;

    public Member(String memberId, String name, String email) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.borrowedItems = new ArrayList<>();
        this.totalFines = 0.0;
    }

    public boolean canBorrow() {
        return borrowedItems.size() < MAX_ITEMS;
    }

    public void addBorrowedItem(LibraryItem item) {
        borrowedItems.add(item);
    }

    public boolean removeBorrowedItem(LibraryItem item) {
        return borrowedItems.remove(item);
    }

    public void addFine(double amount) {
        if (amount > 0) {
            totalFines += amount;
        }
    }

    public void displayInfo() {
        System.out.println("----------------------------------------");
        System.out.printf("%-14s: %s%n", "Member ID", memberId);
        System.out.printf("%-14s: %s%n", "Name", name);
        System.out.printf("%-14s: %s%n", "Email", email);
        System.out.printf("%-14s: RM %.2f%n", "Fines owed", totalFines);
        System.out.printf("%-14s: %d/%d%n", "Borrowed", borrowedItems.size(), MAX_ITEMS);

        if (borrowedItems.isEmpty()) {
            System.out.println("  (no items on loan)");
        } else {
            for (LibraryItem item : borrowedItems) {
                System.out.println("  - [" + item.getItemId() + "] " + item.getTitle()
                        + " (" + item.getItemType() + ")");
            }
        }
    }

    // getters and setters
    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        // very basic check, just making sure there's an @ in it
        if (email != null && email.contains("@")) {
            this.email = email;
        } else {
            System.out.println("  Invalid email, keeping the old one.");
        }
    }

    public ArrayList<LibraryItem> getBorrowedItems() {
        return borrowedItems;
    }

    public double getTotalFines() {
        return totalFines;
    }

    public static int getMaxItems() {
        return MAX_ITEMS;
    }
}

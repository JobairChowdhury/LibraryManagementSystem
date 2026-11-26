import java.util.ArrayList;

/**
 * Library.java
 * Holds all the items and members and does the actual work
 * (adding, searching, borrowing, returning).
 *
 * Notice that the list is ArrayList<LibraryItem>, not three separate lists.
 * Books, Magazines and DVDs all go in the same list because they are all
 * LibraryItems - this is where polymorphism makes life easier.
 */
public class Library {

    private String libraryName;
    private ArrayList<LibraryItem> items;
    private ArrayList<Member> members;

    public Library(String libraryName) {
        this.libraryName = libraryName;
        this.items = new ArrayList<>();
        this.members = new ArrayList<>();
    }

    // ---------------- items ----------------

    public boolean addItem(LibraryItem item) {
        if (findItem(item.getItemId()) != null) {
            System.out.println("  An item with ID " + item.getItemId() + " already exists.");
            return false;
        }
        items.add(item);
        return true;
    }

    public LibraryItem findItem(String itemId) {
        for (LibraryItem item : items) {
            if (item.getItemId().equalsIgnoreCase(itemId)) {
                return item;
            }
        }
        return null;
    }

    public void listAllItems() {
        if (items.isEmpty()) {
            System.out.println("  The library has no items yet.");
            return;
        }
        System.out.println(String.format("%-6s | %-10s | %-32s | %-4s | %-9s",
                "ID", "Type", "Title", "Year", "Status"));
        System.out.println("-".repeat(74));
        for (LibraryItem item : items) {
            System.out.println(item.toRow());
        }
        System.out.println("-".repeat(74));
        System.out.println("Total items: " + items.size());
    }

    public void searchByTitle(String keyword) {
        int found = 0;
        for (LibraryItem item : items) {
            if (item.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                item.displayInfo();   // runtime polymorphism: the right version is picked automatically
                found++;
            }
        }
        if (found == 0) {
            System.out.println("  Nothing matched \"" + keyword + "\".");
        } else {
            System.out.println("----------------------------------------");
            System.out.println("  " + found + " result(s) found.");
        }
    }

    // ---------------- members ----------------

    public boolean addMember(Member member) {
        if (findMember(member.getMemberId()) != null) {
            System.out.println("  Member ID " + member.getMemberId() + " is already taken.");
            return false;
        }
        members.add(member);
        return true;
    }

    public Member findMember(String memberId) {
        for (Member m : members) {
            if (m.getMemberId().equalsIgnoreCase(memberId)) {
                return m;
            }
        }
        return null;
    }

    public void listAllMembers() {
        if (members.isEmpty()) {
            System.out.println("  No members registered.");
            return;
        }
        for (Member m : members) {
            m.displayInfo();
        }
        System.out.println("----------------------------------------");
    }

    // ---------------- borrowing / returning ----------------

    public void borrowItem(String memberId, String itemId) {
        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);

        if (member == null) {
            System.out.println("  Member not found.");
        } else if (item == null) {
            System.out.println("  Item not found.");
        } else if (!item.isAvailable()) {
            System.out.println("  Sorry, \"" + item.getTitle() + "\" is already on loan.");
        } else if (!member.canBorrow()) {
            System.out.println("  " + member.getName() + " has reached the limit of "
                    + Member.getMaxItems() + " items.");
        } else {
            item.setAvailable(false);
            member.addBorrowedItem(item);
            System.out.println("  Done! " + member.getName() + " borrowed \"" + item.getTitle() + "\".");
            System.out.println("  Please return it within " + item.getLoanPeriod() + " days.");
        }
    }

    public void returnItem(String memberId, String itemId, int daysKept) {
        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);

        if (member == null || item == null) {
            System.out.println("  Member or item not found.");
            return;
        }
        if (!member.removeBorrowedItem(item)) {
            System.out.println("  " + member.getName() + " didn't borrow that item.");
            return;
        }

        item.setAvailable(true);
        int daysLate = daysKept - item.getLoanPeriod();

        if (daysLate > 0) {
            // calculateLateFee() is different for Book, Magazine and DVD
            double fee = item.calculateLateFee(daysLate);
            member.addFine(fee);
            System.out.printf("  Returned %d day(s) late. Late fee: RM %.2f%n", daysLate, fee);
        } else {
            System.out.println("  Returned on time. Thank you!");
        }
    }

    // ---------------- summary ----------------

    public void showStatistics() {
        int books = 0, magazines = 0, dvds = 0, onLoan = 0;
        for (LibraryItem item : items) {
            // instanceof is fine here, we only use it for counting
            if (item instanceof Book) {
                books++;
            } else if (item instanceof Magazine) {
                magazines++;
            } else if (item instanceof DVD) {
                dvds++;
            }
            if (!item.isAvailable()) {
                onLoan++;
            }
        }
        double fines = 0;
        for (Member m : members) {
            fines += m.getTotalFines();
        }

        System.out.println("========================================");
        System.out.println("  " + libraryName + " - Summary");
        System.out.println("========================================");
        System.out.printf("  %-22s %d%n", "Books:", books);
        System.out.printf("  %-22s %d%n", "Magazines:", magazines);
        System.out.printf("  %-22s %d%n", "DVDs:", dvds);
        System.out.printf("  %-22s %d%n", "Items on loan:", onLoan);
        System.out.printf("  %-22s %d%n", "Registered members:", members.size());
        System.out.printf("  %-22s RM %.2f%n", "Total fines owed:", fines);
        System.out.printf("  %-22s %d%n", "Items ever created:", LibraryItem.getItemCount());
        System.out.println("========================================");
    }

    public String getLibraryName() {
        return libraryName;
    }
}

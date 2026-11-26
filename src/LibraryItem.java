/**
 * LibraryItem.java
 * This is the abstract parent class for everything in the library
 * (books, magazines and DVDs). We never create a plain "LibraryItem"
 * object, which is why the class is abstract.
 */
public abstract class LibraryItem implements Borrowable {

    // private attributes -> only accessible through getters/setters (encapsulation)
    private String itemId;
    private String title;
    private int yearPublished;
    private boolean available;

    // keeps track of how many items have been created so far
    private static int itemCount = 0;

    public LibraryItem(String itemId, String title, int yearPublished) {
        this.itemId = itemId;
        this.title = title;
        setYearPublished(yearPublished);   // reuse the validation in the setter
        this.available = true;             // new items start on the shelf
        itemCount++;
    }

    // ---------- abstract methods (each subclass MUST implement these) ----------

    public abstract String getItemType();

    // ---------- shared behaviour ----------

    /**
     * Prints the common details. Subclasses override this and call
     * super.displayInfo() first, then add their own extra lines.
     */
    public void displayInfo() {
        System.out.println("----------------------------------------");
        System.out.printf("%-14s: %s%n", "Type", getItemType());
        System.out.printf("%-14s: %s%n", "Item ID", itemId);
        System.out.printf("%-14s: %s%n", "Title", title);
        System.out.printf("%-14s: %d%n", "Year", yearPublished);
        System.out.printf("%-14s: %s%n", "Status", available ? "Available" : "On loan");
    }

    // one-line version used when listing everything in a table
    public String toRow() {
        return String.format("%-6s | %-10s | %-32s | %-4d | %-9s",
                itemId, getItemType(), shorten(title, 32), yearPublished,
                available ? "Available" : "On loan");
    }

    // small helper so long titles don't break the table layout
    private String shorten(String text, int max) {
        if (text.length() <= max) {
            return text;
        }
        return text.substring(0, max - 3) + "...";
    }

    // ---------- getters and setters ----------

    public String getItemId() {
        return itemId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title != null && !title.trim().isEmpty()) {
            this.title = title.trim();
        }
    }

    public int getYearPublished() {
        return yearPublished;
    }

    public void setYearPublished(int yearPublished) {
        // a simple sanity check, nothing fancy
        if (yearPublished < 1450 || yearPublished > 2100) {
            System.out.println("  (Year looked wrong, so it was set to 2000)");
            this.yearPublished = 2000;
        } else {
            this.yearPublished = yearPublished;
        }
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public static int getItemCount() {
        return itemCount;
    }
}

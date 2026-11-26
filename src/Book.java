/**
 * Book.java
 * A Book is a LibraryItem with an author, ISBN and page count.
 */
public class Book extends LibraryItem {

    private String author;
    private String isbn;
    private int pages;

    public Book(String itemId, String title, int yearPublished,
                String author, String isbn, int pages) {
        super(itemId, title, yearPublished);   // let the parent set the common fields
        this.author = author;
        this.isbn = isbn;
        setPages(pages);
    }

    @Override
    public String getItemType() {
        return "Book";
    }

    @Override
    public int getLoanPeriod() {
        return 14;   // books can be kept for two weeks
    }

    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate * 0.50;   // RM0.50 per day
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf("%-14s: %s%n", "Author", author);
        System.out.printf("%-14s: %s%n", "ISBN", isbn);
        System.out.printf("%-14s: %d%n", "Pages", pages);
        System.out.printf("%-14s: %d days%n", "Loan period", getLoanPeriod());
    }

    // getters and setters
    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = (pages > 0) ? pages : 1;   // can't have a book with 0 pages
    }
}

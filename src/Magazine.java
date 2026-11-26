/**
 * Magazine.java
 * Magazines are shorter loans and the fine is cheaper than books.
 */
public class Magazine extends LibraryItem {

    private int issueNumber;
    private String publisher;

    public Magazine(String itemId, String title, int yearPublished,
                    int issueNumber, String publisher) {
        super(itemId, title, yearPublished);
        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }

    @Override
    public String getItemType() {
        return "Magazine";
    }

    @Override
    public int getLoanPeriod() {
        return 7;
    }

    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate * 0.20;   // RM0.20 per day
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf("%-14s: %d%n", "Issue no.", issueNumber);
        System.out.printf("%-14s: %s%n", "Publisher", publisher);
        System.out.printf("%-14s: %d days%n", "Loan period", getLoanPeriod());
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(int issueNumber) {
        this.issueNumber = issueNumber;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }
}

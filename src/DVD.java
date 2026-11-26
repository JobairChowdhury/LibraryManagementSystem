/**
 * DVD.java
 * DVDs only go out for 3 days and have the highest late fee,
 * plus a flat RM2.00 charge once they're late at all.
 */
public class DVD extends LibraryItem {

    private String director;
    private int durationMinutes;

    public DVD(String itemId, String title, int yearPublished,
               String director, int durationMinutes) {
        super(itemId, title, yearPublished);
        this.director = director;
        this.durationMinutes = durationMinutes;
    }

    @Override
    public String getItemType() {
        return "DVD";
    }

    @Override
    public int getLoanPeriod() {
        return 3;
    }

    @Override
    public double calculateLateFee(int daysLate) {
        if (daysLate <= 0) {
            return 0;
        }
        return 2.00 + daysLate * 1.00;   // flat RM2 + RM1 per day
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf("%-14s: %s%n", "Director", director);
        System.out.printf("%-14s: %d min%n", "Duration", durationMinutes);
        System.out.printf("%-14s: %d days%n", "Loan period", getLoanPeriod());
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }
}

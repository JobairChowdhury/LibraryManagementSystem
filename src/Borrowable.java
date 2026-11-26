/**
 * Borrowable.java
 * Anything that can be borrowed from the library has to follow this "contract".
 * I used an interface here so that the borrowing rules are separate from
 * the item details themselves.
 */
public interface Borrowable {

    // how many days a member can keep the item before it's late
    int getLoanPeriod();

    // every item type charges a different fine, so the subclass decides
    double calculateLateFee(int daysLate);
}

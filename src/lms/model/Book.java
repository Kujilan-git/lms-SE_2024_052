package lms.model;

public class Book extends LibraryItem implements Reservable {
    private String author;
    private Member reservedBy;

    public Book(String id, String title, String author) {
        super(id, title);
        setAuthor(author);
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Author cannot be blank");
        }
        this.author = author;
    }

    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate * 10.0;
    }

    @Override
    public void reserve(Member m) {
        if (m == null) {
            throw new IllegalArgumentException("Member cannot be null");
        }
        if (isReserved()) {
            System.out.println(getTitle() + " is already reserved.");
            return;
        }
        reservedBy = m;
        System.out.println(getTitle() + " reserved for " + m.getName());
    }

    @Override
    public void cancelReservation() {
        if (!isReserved()) {
            System.out.println(getTitle() + " has no reservation to cancel.");
            return;
        }
        System.out.println("Reservation of " + getTitle() + " for "
                + reservedBy.getName() + " cancelled.");
        reservedBy = null;
    }

    @Override
    public boolean isReserved() {
        return reservedBy != null;
    }
}
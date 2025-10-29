package Library;

import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<User> users = new ArrayList<>();

    // 14 days late policy  )
    private static final long DUE_PERIOD_MS = 14L * 24 * 60 * 60 * 1000;

    // lets us skip ahead in time for testing
    private long timeOffsetMs = 0;

    public void addBook(Book book) { books.add(book); }
    public void addUser(User user) { users.add(user); }

    public Book findBook(String bookId) {
        for (Book b : books) if (b.getId().equals(bookId)) return b;
        return null;
    }

    public User findUser(String userId) {
        for (User u : users) if (u.getId().equals(userId)) return u;
        return null;
    }

    public boolean isAvailable(String bookId) {
        Book book = findBook(bookId);
        return book != null && book.isAvailable();
    }

    public ArrayList<Book> listAllBooks() { return books; }
    public ArrayList<User> listAllUsers() { return users; }

    // from Sprint 2 (records borrow time now)
    public void borrowBook(String userId, String bookId) throws InvalidBookIDException {
        Book book = findBook(bookId);
        if (book == null) throw new InvalidBookIDException("Book ID " + bookId + " not found.");

        User user = findUser(userId);
        if (user == null) {
            System.out.println("User not found.");
            return;
        }
        if (!book.isAvailable()) {
            System.out.println("Sorry, that book is already borrowed.");
            return;
        }

        book.setAvailable(false);
        user.addBorrow(bookId, System.currentTimeMillis()); // <-- record time
        System.out.println(user.getName() + " borrowed \"" + book.getTitle() + "\".");
    }

    // skip days method
    public void skipDays(long days) {
        long millis = days * 24L * 60 * 60 * 1000;
        timeOffsetMs += millis;
        System.out.println("⏩ Skipped ahead " + days + " day(s).");
    }

    // new in Sprint 3
    public void returnBook(String userId, String bookId)
            throws InvalidBookIDException, OverdueBookException {

        Book book = findBook(bookId);
        if (book == null) throw new InvalidBookIDException("Book ID " + bookId + " not found.");

        User user = findUser(userId);
        if (user == null) {
            System.out.println("User not found.");
            return;
        }
        if (!user.hasBorrowed(bookId)) {
            System.out.println("That user didn’t borrow this book.");
            return;
        }

        long borrowedAt = user.borrowedAt(bookId);
        long now = System.currentTimeMillis() + timeOffsetMs;
        long elapsed = now - borrowedAt;

        // Mark as returned first (so the system state is correct)
        user.removeBorrow(bookId);
        book.setAvailable(true);

        if (elapsed > DUE_PERIOD_MS) {
            long daysLate = (elapsed - DUE_PERIOD_MS) / (24L * 60 * 60 * 1000);
            // throw after state is fixed; caller can show penalty message
            throw new OverdueBookException(
                    "Overdue return for book " + bookId + " (" + Math.max(1, daysLate) + " day(s) late)."
            );
        }

        System.out.println(user.getName() + " returned \"" + book.getTitle() + "\" on time.");
    }
}

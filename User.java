package Library;

import java.util.ArrayList;

public class User {
    private String id;
    private String name;

    // Each borrow has bookId + timestamp
    private static class BorrowRecord {
        String bookId;
        long borrowedAt;
        BorrowRecord(String bookId, long borrowedAt) {
            this.bookId = bookId;
            this.borrowedAt = borrowedAt;
        }
    }

    private ArrayList<BorrowRecord> borrowed = new ArrayList<>();

    public User(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() { return id; }
    public String getName() { return name; }

    // ------- helpers used by Library -------
    public void addBorrow(String bookId, long when) {
        borrowed.add(new BorrowRecord(bookId, when));
    }

    public boolean removeBorrow(String bookId) {
        for (int i = 0; i < borrowed.size(); i++) {
            if (borrowed.get(i).bookId.equals(bookId)) {
                borrowed.remove(i);
                return true;
            }
        }
        return false;
    }

    public boolean hasBorrowed(String bookId) {
        for (BorrowRecord r : borrowed) {
            if (r.bookId.equals(bookId)) return true;
        }
        return false;
    }

    public long borrowedAt(String bookId) {
        for (BorrowRecord r : borrowed) {
            if (r.bookId.equals(bookId)) return r.borrowedAt;
        }
        return -1L; // not found
    }

    public ArrayList<String> getBorrowedBookIds() {
        ArrayList<String> ids = new ArrayList<>();
        for (BorrowRecord r : borrowed) ids.add(r.bookId);
        return ids;
    }

    @Override
    public String toString() {
        return "User{id='" + id + "', name='" + name + "', borrowed=" + getBorrowedBookIds() + "}";
    }
}

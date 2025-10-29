package Library;

public class Book {
    private String title;
    private String id;
    private boolean available;

    // Constructor — runs when you make a new Book
    public Book(String title, String id) {
        this.title = title;
        this.id = id;
        this.available = true; // every new book starts available
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public String getId() {
        return id;
    }

    public boolean isAvailable() {
        return available;
    }

    // Setter (the Library will use this when borrowing/returning)
    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", id='" + id + '\'' +
                ", available=" + available +
                '}';
    }
}


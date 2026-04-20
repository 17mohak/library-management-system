// Demonstrates Inheritance (extends LibraryItem)
public class Book extends LibraryItem {
    private String author;
    private boolean isAvailable;

    // Default Constructor
    public Book() {
        super();
        this.isAvailable = true;
    }

    // Overloaded Constructor (Demonstrates Method Overloading)
    public Book(int id, String title, String author, boolean isAvailable) {
        super(id, title);
        this.author = author;
        this.isAvailable = isAvailable;
    }

    // Constructor without ID (useful for adding new books to DB)
    public Book(String title, String author) {
        super(0, title);
        this.author = author;
        this.isAvailable = true;
    }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }

    // Demonstrates Polymorphism (Method Overriding)
    @Override
    public void displayDetails() {
        String status = isAvailable ? "Available" : "Checked Out";
        System.out.printf("ID: %d | Title: %-20s | Author: %-15s | Status: %s%n",
                getId(), getTitle(), author, status);
    }
}
// Demonstrates Abstraction
public abstract class LibraryItem {
    // Demonstrates Encapsulation (private fields)
    private int id;
    private String title;

    // Constructors
    public LibraryItem() {}

    public LibraryItem(int id, String title) {
        this.id = id;
        this.title = title;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    // Abstract method (forces child classes to implement)
    public abstract void displayDetails();
}
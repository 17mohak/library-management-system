import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DatabaseConfig.initializeDatabase();
        BookDAO bookDAO = new BookDAO();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Checkout Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Exit");
            System.out.print("Choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            try {
                if (choice == 1) {
                    System.out.print("Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Author: ");
                    String author = scanner.nextLine();
                    bookDAO.addBook(new Book(title, author));
                } else if (choice == 2) {
                    for (Book b : bookDAO.getAllBooks()) {
                        b.displayDetails();
                    }
                } else if (choice == 3) {
                    System.out.print("Enter Book ID to checkout: ");
                    int id = scanner.nextInt();
                    bookDAO.updateBookStatus(id, false);
                } else if (choice == 4) {
                    System.out.print("Enter Book ID to delete: ");
                    int id = scanner.nextInt();
                    bookDAO.deleteBook(id);
                } else if (choice == 5) {
                    break;
                }
            } catch (Exception e) {
                System.out.println("Invalid input.");
                scanner.nextLine();
            }
        }
        scanner.close();
    }
}
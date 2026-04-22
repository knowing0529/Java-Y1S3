import java.util.ArrayList;

public class LibraryManager {

    private ArrayList<Book> books = new ArrayList<>();

    public LibraryManager() {
        books.add(new Book(1, "Java Programming"));
        books.add(new Book(2, "Database System"));
        books.add(new Book(3, "Data Structure"));
    }

    public void showAvailableBooks() {
        System.out.println("\nAvailable Books:");
        System.out.printf("%-4s %-20s\n", "ID", "Book Name");
        System.out.println("-------------------------");


        for (Book b : books) {
            if (!b.getBorrowed()) {
                System.out.printf("%-4d %-20s\n", b.getId(), b.getName());
            }
        }
    }

    public void showUserBooks(String username) {
        System.out.println("\nYour Borrowed Books:");
        System.out.printf("%-5s %-20s\n", "ID", "Book Name");
        System.out.println("-------------------------");


        for (Book b : books) {
            if (b.getBorrowedBy().equals(username)) {
                System.out.printf("%-5d %-20s\n", b.getId(), b.getName());
            }
        }
    }

    public boolean borrowBook(int id, String username) {
        for (Book b : books) {
            if (b.getId() == id && !b.getBorrowed()) {
                b.borrow(username);
                return true;
            }
        }
        return false;
    }

    public boolean returnBook(int id, String username) {
        for (Book b : books) {
            if (b.getId() == id && b.getBorrowedBy().equals(username)) {
                b.returnBook();
                return true;
            }
        }
        return false;
    }

    public void addBook(int id, String name) {
        books.add(new Book(id, name));
    }

    public void deleteBook(int id) {
        boolean removed = books.removeIf(b -> b.getId() == id);

        if (removed) {
            System.out.println("Book Deleted!");
        } else {
            System.out.println("Book Not Found!");
        }
    }

    public void checkLoan() {
        System.out.println("\nLoan Records:");
        System.out.println("-------------------------");

        for (Book b : books) {
            if (b.getBorrowed()) {
                System.out.println(b.getName() + " borrowed by " + b.getBorrowedBy());
            }
        }
    }
}
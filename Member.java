import java.util.Scanner;

public class Member extends Person {

    private int borrowedCount;
    private Scanner sc = new Scanner(System.in);

    public Member(){}

    public Member(String username, String password) {
        super(username, password);
        this.borrowedCount = 0;
    }

    public int getBorrowedCount(){
        return borrowedCount;
    }

    public void setBorrowedCount(int borrowedCount){
        this.borrowedCount = borrowedCount;
    }

    public int showMemberMenu() {
        System.out.println("\nWelcome, " + super.getUsername());
        System.out.println("1. Borrow Book");
        System.out.println("2. Return Book");
        System.out.println("3. Change Password");
        System.out.println("4. Logout");
        System.out.print("Enter a number: ");

        try {
            return sc.nextInt();
        } catch (Exception e) {
            sc.nextLine();
            return -1;
        }
    }

    public void borrowBook(LibraryManager library) {
        library.showAvailableBooks();

        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();

        if (id <= 0) {
            System.out.println("Invalid ID!");
            return;
        }

        if (library.borrowBook(id, super.getUsername())) {
            borrowedCount++;
            System.out.println("Book Borrowed!");
        } else {
            System.out.println("Invalid Book!");
        }
    }

    public void returnBook(LibraryManager library) {
        library.showUserBooks(super.getUsername());

        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();

        if (library.returnBook(id, super.getUsername())) {
            if (borrowedCount > 0) {
                borrowedCount--;
            }
            System.out.println("Book Returned!");
        } else {
            System.out.println("Invalid Book!");
        }
    }

    public void changePassword() {
        sc.nextLine();

        System.out.print("\nNew Password: ");
        String p1 = sc.nextLine();

        System.out.print("Confirm Password: ");
        String p2 = sc.nextLine();

        if (p1.equals(p2)) {
            setPassword(p1);
            System.out.println("Updated!");
        } else {
            System.out.println("Password not match!");
        }
    }

    public String getRole() {
        return "Member";
    }

    public String toString(){
        return "Member: " + super.getUsername();
    }
}
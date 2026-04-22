import java.util.Scanner;

public class Admin extends Person {

    private String level;
    private Scanner sc = new Scanner(System.in);

    public Admin(){}

    public Admin(String username, String password) {
        super(username, password);
        this.level = "Super";
    }

    public String getLevel(){
        return level;
    }

    public void setLevel(String level){
        this.level = level;
    }

    public int showAdminMenu() {
        System.out.println("\nWelcome Admin");
        System.out.println("1. Add Book");
        System.out.println("2. Check Loan");
        System.out.println("3. Delete Book");
        System.out.println("4. Logout");
        System.out.print("Enter a number: ");

        try {
            return sc.nextInt();
        } catch (Exception e) {
            sc.nextLine();
            return -1;
        }
    }

    public void addBook(LibraryManager library) {
        sc.nextLine();

        System.out.print("\nBook ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Book Name: ");
        String name = sc.nextLine();

        library.addBook(id, name);
        System.out.println("Book Added!");
    }

    public void viewLoanRecords(LibraryManager library) {
        library.checkLoan();
    }

    public void deleteBook(LibraryManager library) {
        System.out.print("\nEnter Book ID to delete: ");
        int id = sc.nextInt();
        library.deleteBook(id);
    }

    public String getRole() {
        return "Admin";
    }

    public String toString() {
        return "Admin: " + super.getUsername();
    }
}
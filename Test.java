import java.util.Scanner;

public class Test {

    static Scanner sc = new Scanner(System.in);
    static LibraryManager library = new LibraryManager();
    static AuthService auth = new AuthService();

    public static void main(String[] args) {

        while (true) {

            int choice = showMainMenu();

            switch (choice) {
                case 1:
                    memberLogin();
                    break;
                case 2:
                    adminLogin();
                    break;
                case 3:
                    register();
                    break;
                case 4:
                    System.out.println("Have a nice day.Bye!");
                    return;
                default:
                    System.out.println("Invalid!");
            }
        }
    }

    public static int showMainMenu() {
        System.out.println(" _____   _____   _____   __  __    _______   ______  ______ ______");
        System.out.println("| |_| | / __  | / __  | | | /  |  |__   __| | |_| | |  ___| |  ___|");
        System.out.println("|____/  | | | | | | | | | |/_ /      | |    |  ___/ | |__|  | |__|");
        System.out.println("| |_| | | |_| | | |_| | | -_ -_      | |    |  _-_  | |___  | |___");
        System.out.println("|____/  |_____/ |_____/ |_| -__|     |_|    |_| -_| |_____| |_____|");
        System.out.println("\n1. Login Member");
        System.out.println("2. Login Admin");
        System.out.println("3. Register Member");
        System.out.println("4. Exit");
        System.out.print("Enter: ");

        try {
            return sc.nextInt();
        } catch (Exception e) {
            sc.nextLine();
            return -1;
        }
    }

    static void register() {
        sc.nextLine();

        System.out.print("\n=====Register Form===== ");
        System.out.print("\nUsername: ");
        String username = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        auth.registerMember(username, password);
    }

    static void memberLogin() {
        sc.nextLine();

        System.out.print("\n=====Login Page===== ");
        System.out.print("\nUsername: ");
        String username = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        Member member = auth.loginMember(username, password);

        if (member != null) {
            memberMenu(member);
        } else {
            System.out.println("Login Failed!");
        }
    }

    static void memberMenu(Member member) {

        while (true) {

            int choice = member.showMemberMenu();

            switch (choice) {
                case 1:
                    member.borrowBook(library);
                    break;

                case 2:
                    member.returnBook(library);
                    break;

                case 3:
                    member.changePassword();
                    break;

                case 4:
                    return;

                default:
                    System.out.println("Invalid!");
            }
        }
    }

    static void adminLogin() {
        sc.nextLine();

        System.out.print("\n=====Login Page===== ");
        System.out.print("\nUsername: ");
        String username = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        Admin admin = auth.loginAdmin(username, password);

        if (admin != null) {
            adminMenu(admin);
        } else {
            System.out.println("Login Failed!");
        }
    }

    static void adminMenu(Admin admin) {

        while (true) {

            int choice = admin.showAdminMenu();

            switch (choice) {
                case 1:
                    admin.addBook(library);
                    break;

                case 2:
                    admin.viewLoanRecords(library);
                    break;

                case 3:
                    admin.deleteBook(library);
                    break;

                case 4:
                    return;

                default:
                    System.out.println("Invalid!");
            }
        }
    }
}
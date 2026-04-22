import java.util.ArrayList;

public class AuthService {

    private ArrayList<Member> members = new ArrayList<>();
    private Admin admin = new Admin("admin", "123");

    public void registerMember(String username, String password) {
        
        for (Member m : members) {
            if (m.getUsername().equals(username)) {
                System.out.println("Username already exists!");
                return;
            }
        }
        
        members.add(new Member(username, password));
        System.out.println("Member Registered!");
    }

    public Member loginMember(String username, String password) {
        for (Member m : members) {
            if (m.getUsername().equals(username) && m.getPassword().equals(password)) {
                return m;
            }
        }
        return null;
    }

    public Admin loginAdmin(String username, String password) {
        if (admin.getUsername().equals(username) && admin.getPassword().equals(password)) {
            return admin;
        }
        return null;
    }
}
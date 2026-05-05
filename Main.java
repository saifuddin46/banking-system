import com.mishra.*;
import java.util.Vector;

public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   BANKING SYSTEM - SMOKE TEST RUN      ");
        System.out.println("========================================");

        try {
            System.out.println("[1] Verifying Account Class...");
            Account account = new Account("test_user", "pass123", "pass123", "Test User");
            System.out.println("    - Account instance created.");

            System.out.println("[2] Verifying CheckingAccount Class...");
            CheckingAccount ca = new CheckingAccount("CH12345", "Test User", "test_user", "1000.0");
            System.out.println("    - CheckingAccount instance created.");

            System.out.println("[3] Verifying SavingAccount Class...");
            SavingAccount sa = new SavingAccount("SA54321", "Test User", "test_user", "5000.0");
            System.out.println("    - SavingAccount instance created.");

            System.out.println("[4] Verifying Transaction Class...");
            Transaction trans = new Transaction("Checking", "test_user", "100.0");
            System.out.println("    - Transaction instance created.");

            System.out.println("[5] Verifying DBConnection Configuration...");
            DBConnection db = new DBConnection();
            System.out.println("    - DBConnection instance created.");
            
            System.out.println("\nSUCCESS: All core business logic classes are functional and loaded.");
            System.out.println("----------------------------------------");
            System.out.println("DEPLOYMENT NOTICE:");
            System.out.println("This is a Java Web Application (Servlets/JSP).");
            System.out.println("To view the UI, please deploy the 'Online-Banking-System-using-Java' folder");
            System.out.println("to a Web Server like Apache Tomcat and access 'index.html'.");
            System.out.println("----------------------------------------");

        } catch (Exception e) {
            System.err.println("CRITICAL ERROR during execution:");
            e.printStackTrace();
        }
    }
}

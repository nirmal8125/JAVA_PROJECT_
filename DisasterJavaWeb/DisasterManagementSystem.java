import java.sql.*;
import java.util.Scanner;

public class DisasterManagementSystem {

    static final String DB_URL = "jdbc:mysql://localhost:3306/disaster_db";
    static final String USER = "root";
    static final String PASSWORD = "Tanu@1234";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try (Connection con = DriverManager.getConnection(DB_URL, USER, PASSWORD)) {

            System.out.println("Connected to Database!");

            while (true) {
                System.out.println("\n1. Add Alert");
                System.out.println("2. View Alerts");
                System.out.println("3. Update Status");
                System.out.println("4. Delete Alert");
                System.out.println("5. Exit");

                int ch = sc.nextInt();

                switch (ch) {
                    case 1:
                        addAlert(con, sc);
                        break;
                    case 2:
                        viewAlerts(con);
                        break;
                    case 3:
                        updateAlert(con, sc);
                        break;
                    case 4:
                        deleteAlert(con, sc);
                        break;
                    case 5:
                        return;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void addAlert(Connection con, Scanner sc) throws Exception {
        sc.nextLine();
        System.out.print("Location: ");
        String loc = sc.nextLine();

        System.out.print("Type: ");
        String type = sc.nextLine();

        System.out.print("Severity: ");
        String sev = sc.nextLine();

        String q = "INSERT INTO alerts(location,type,severity,status) VALUES(?,?,?, 'Active')";

        PreparedStatement ps = con.prepareStatement(q);
        ps.setString(1, loc);
        ps.setString(2, type);
        ps.setString(3, sev);

        ps.executeUpdate();
        System.out.println("Alert Added!");
    }

    static void viewAlerts(Connection con) throws Exception {
        ResultSet rs = con.createStatement().executeQuery("SELECT * FROM alerts");

        while (rs.next()) {
            System.out.println(
                    rs.getInt(1) + " | " +
                    rs.getString(2) + " | " +
                    rs.getString(3) + " | " +
                    rs.getString(4) + " | " +
                    rs.getString(5)
            );
        }
    }

    static void updateAlert(Connection con, Scanner sc) throws Exception {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        sc.nextLine();
        System.out.print("New Status: ");
        String status = sc.nextLine();

        PreparedStatement ps = con.prepareStatement(
                "UPDATE alerts SET status=? WHERE id=?");

        ps.setString(1, status);
        ps.setInt(2, id);

        ps.executeUpdate();
        System.out.println("Updated!");
    }

    static void deleteAlert(Connection con, Scanner sc) throws Exception {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        PreparedStatement ps = con.prepareStatement(
                "DELETE FROM alerts WHERE id=?");

        ps.setInt(1, id);
        ps.executeUpdate();

        System.out.println("Deleted!");
    }
}
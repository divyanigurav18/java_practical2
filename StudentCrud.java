import java.sql.*;
import java.util.Scanner;

public class StudentCrud {

    public static void main(String[] args) throws Exception {

        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String pass = "root"; // change this

        Connection con = DriverManager.getConnection(url, user, pass);
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Insert  2. View  3. Update  4. Delete  5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                // CREATE
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine(); // clear buffer
                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                PreparedStatement ps = con.prepareStatement("INSERT INTO student VALUES (?, ?)");
                ps.setInt(1, id);
                ps.setString(2, name);
                ps.executeUpdate();
                System.out.println("Inserted!");

            } else if (choice == 2) {
                // READ
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM student");
                while (rs.next()) {
                    System.out.println(rs.getInt("id") + " | " + rs.getString("name"));
                }

            } else if (choice == 3) {
                // UPDATE
                System.out.print("Enter ID to update: ");
                int id = sc.nextInt();
                sc.nextLine(); // clear buffer
                System.out.print("Enter New Name: ");
                String name = sc.nextLine();

                PreparedStatement ps = con.prepareStatement("UPDATE student SET name = ? WHERE id = ?");
                ps.setString(1, name);
                ps.setInt(2, id);
                ps.executeUpdate();
                System.out.println("Updated!");

            } else if (choice == 4) {
                // DELETE
                System.out.print("Enter ID to delete: ");
                int id = sc.nextInt();

                PreparedStatement ps = con.prepareStatement("DELETE FROM student WHERE id = ?");
                ps.setInt(1, id);
                ps.executeUpdate();
                System.out.println("Deleted!");

            } else if (choice == 5) {
                con.close();
                sc.close();
                System.out.println("Exited.");
                break;
            }
        }
    }
}

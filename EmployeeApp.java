import java.sql.*;
import java.util.Scanner;

public class EmployeeApp {

    static final String URL = "jdbc:mysql://localhost:3306/company";
    static final String USER = "root";
    static final String PASS = "root123";

    public static void main(String[] args) {

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             Scanner sc = new Scanner(System.in)) {

            int choice;

            do {
                System.out.println("\n1.Add 2.View 3.Update 4.Delete 5.Exit");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Name: ");
                        String name = sc.next();
                        System.out.print("Salary: ");
                        double sal = sc.nextDouble();

                        PreparedStatement ps = con.prepareStatement(
                                "INSERT INTO employee(name,salary) VALUES (?,?)");
                        ps.setString(1, name);
                        ps.setDouble(2, sal);
                        ps.executeUpdate();
                        System.out.println("Employee added");
                        break;

                    case 2:
                        ResultSet rs = con.createStatement()
                                .executeQuery("SELECT * FROM employee");

                        while (rs.next()) {
                            System.out.println(
                                    rs.getInt(1) + " " +
                                    rs.getString(2) + " " +
                                    rs.getDouble(3));
                        }
                        break;

                    case 3:
                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        System.out.print("New Salary: ");
                        double newSal = sc.nextDouble();

                        PreparedStatement ps2 = con.prepareStatement(
                                "UPDATE employee SET salary=? WHERE id=?");
                        ps2.setDouble(1, newSal);
                        ps2.setInt(2, id);
                        ps2.executeUpdate();
                        System.out.println("Updated");
                        break;

                    case 4:
                        System.out.print("ID: ");
                        int del = sc.nextInt();

                        PreparedStatement ps3 = con.prepareStatement(
                                "DELETE FROM employee WHERE id=?");
                        ps3.setInt(1, del);
                        ps3.executeUpdate();
                        System.out.println("Deleted");
                        break;
                }

            } while (choice != 5);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
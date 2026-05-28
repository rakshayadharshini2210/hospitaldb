import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class AddPatient {

    public static void addPatient() {

        try {

            Connection con =
                    DBConnection.getConnection();

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Patient ID : ");
            int id = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter Patient Name : ");
            String name = sc.nextLine();

            System.out.print("Enter Gender : ");
            String gender = sc.nextLine();

            System.out.print("Enter Age : ");
            int age = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter Phone Number : ");
            String phone = sc.nextLine();

            String query =
                    "INSERT INTO patient VALUES(?,?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, gender);
            ps.setInt(4, age);
            ps.setString(5, phone);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "Patient Added Successfully");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Hospital Management System =====");

            System.out.println("1. Add Patient");
            System.out.println("2. Add Doctor");
            System.out.println("3. Add Disease");
            System.out.println("4. Add Appointment");
            System.out.println("5. Exit");

            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                // ================= PATIENT =================

                case 1:

                    try {

                        Connection con =
                                DBConnection.getConnection();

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

                    break;

                // ================= DOCTOR =================

                case 2:

                    try {

                        Connection con =
                                DBConnection.getConnection();

                        System.out.print("Enter Doctor ID : ");
                        int doctorId = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Doctor Name : ");
                        String doctorName = sc.nextLine();

                        System.out.print("Enter Specialization : ");
                        String specialization = sc.nextLine();

                        System.out.print("Enter Experience : ");
                        int experience = sc.nextInt();

                        String query =
                                "INSERT INTO doctor VALUES(?,?,?,?)";

                        PreparedStatement ps =
                                con.prepareStatement(query);

                        ps.setInt(1, doctorId);
                        ps.setString(2, doctorName);
                        ps.setString(3, specialization);
                        ps.setInt(4, experience);

                        int rows = ps.executeUpdate();

                        if (rows > 0) {

                            System.out.println(
                                    "Doctor Added Successfully");
                        }

                        con.close();

                    } catch (Exception e) {

                        System.out.println(e);
                    }

                    break;

                // ================= DISEASE =================

                case 3:

                    try {

                        Connection con =
                                DBConnection.getConnection();

                        System.out.print("Enter Disease ID : ");
                        int diseaseId = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Disease Name : ");
                        String diseaseName = sc.nextLine();

                        System.out.print("Enter Symptoms : ");
                        String symptoms = sc.nextLine();

                        String query =
                                "INSERT INTO disease VALUES(?,?,?)";

                        PreparedStatement ps =
                                con.prepareStatement(query);

                        ps.setInt(1, diseaseId);
                        ps.setString(2, diseaseName);
                        ps.setString(3, symptoms);

                        int rows = ps.executeUpdate();

                        if (rows > 0) {

                            System.out.println(
                                    "Disease Added Successfully");
                        }

                        con.close();

                    } catch (Exception e) {

                        System.out.println(e);
                    }

                    break;

                // ================= APPOINTMENT =================

                case 4:

                    try {

                        Connection con =
                                DBConnection.getConnection();

                        System.out.print("Enter Appointment ID : ");
                        int appointmentId = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Patient Name : ");
                        String patientName = sc.nextLine();

                        System.out.print("Enter Doctor Name : ");
                        String doctor = sc.nextLine();

                        System.out.print("Enter Appointment Date (YYYY-MM-DD) : ");
                        String date = sc.nextLine();

                        System.out.print("Enter Disease Name : ");
                        String disease = sc.nextLine();

                        String query =
                                "INSERT INTO appointment VALUES(?,?,?,?,?)";

                        PreparedStatement ps =
                                con.prepareStatement(query);

                        ps.setInt(1, appointmentId);
                        ps.setString(2, patientName);
                        ps.setString(3, doctor);
                        ps.setString(4, date);
                        ps.setString(5, disease);

                        int rows = ps.executeUpdate();

                        if (rows > 0) {

                            System.out.println(
                                    "Appointment Added Successfully");
                        }

                        con.close();

                    } catch (Exception e) {

                        System.out.println(e);
                    }

                    break;

                // ================= EXIT =================

                case 5:

                    System.out.println("Exiting...");
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}
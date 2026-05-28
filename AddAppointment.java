import java.util.Scanner;

public class AddAppointment {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int appointmentId;
        String patientName;
        String doctorName;
        String appointmentDate;

        System.out.print("Enter Appointment ID : ");
        appointmentId = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Patient Name : ");
        patientName = sc.nextLine();

        System.out.print("Enter Doctor Name : ");
        doctorName = sc.nextLine();

        System.out.print("Enter Appointment Date : ");
        appointmentDate = sc.nextLine();

        System.out.println("\nAppointment Booked Successfully");

        System.out.println("Appointment ID : " + appointmentId);
        System.out.println("Patient Name : " + patientName);
        System.out.println("Doctor Name : " + doctorName);
        System.out.println("Appointment Date : " + appointmentDate);
    }
}

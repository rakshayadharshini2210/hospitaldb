import java.util.Scanner;

public class AddDoctor {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int doctorId;
        String doctorName;
        String specialization;

        System.out.print("Enter Doctor ID : ");
        doctorId = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Doctor Name : ");
        doctorName = sc.nextLine();

        System.out.print("Enter Specialization : ");
        specialization = sc.nextLine();

        System.out.println("\nDoctor Added Successfully");

        System.out.println("Doctor ID : " + doctorId);
        System.out.println("Doctor Name : " + doctorName);
        System.out.println("Specialization : " + specialization);
    }
}
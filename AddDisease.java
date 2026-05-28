import java.util.Scanner;

public class AddDisease {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String diseaseName;
        String symptoms;

        System.out.print("Enter Disease Name : ");
        diseaseName = sc.nextLine();

        System.out.print("Enter Symptoms : ");
        symptoms = sc.nextLine();

        System.out.println("\nDisease Added Successfully");

        System.out.println("Disease Name : " + diseaseName);
        System.out.println("Symptoms : " + symptoms);
    }
}
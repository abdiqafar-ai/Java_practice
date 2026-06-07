// import Scanner
import java.util.Scanner;

public class ExerciseOne {
    public static void main (String[] args) {
    //    create a scanner object
       try(Scanner input = new Scanner(System.in)){
        //  Question 1
        System.out.print("Enter name: ");
        String name = input.nextLine();

        System.out.print("Enter age: ");
        int age = input.nextInt();
        input.nextLine(); 

        System.out.print("Course: ");
        String course = input.nextLine();

        System.out.println("\n----- STUDENT DETAILS -----");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);

        // Question 2
        System.out.print("Server Name: ");
        String serverName = input.nextLine();

        System.out.print("CPU Usage: ");
        double cpuUsage = input.nextDouble();
        input.nextLine();

        System.out.println("Server Name: " + serverName);
        System.out.println("CPU Usage: " + cpuUsage + "%");

       }
    }
}

// import scanner from java.util.Scanner
import java.util.Scanner;

public class MyScannerTest {
    public static void main (String[] args) {
        // create a scanner object
       try(Scanner input = new Scanner(System.in)) {
        
        System.out.print("Enter your name: ");

        String name = input.nextLine();

        System.out.println("Hello " + name);


        // Cloud example
        System.out.println("Emter CPU Usage: ");
        double cpuUsage = input.nextDouble();

        System.out.println("Current CPU Usage: " + cpuUsage + "%");



        //  Real machine examples
        System.out.println("Enter model accuracy: ");
        double accuracy = input.nextDouble();
        double errorRate = 100 - accuracy;
        System.out.println("Error Rate: " + errorRate + "%");
    }

        // close the scanner to fix the warning
        // input.close();
    }
}

import java.util.Scanner;

public class Main {
    public static void main (String [] args) {
        System.out.println("Hello World!");
        Student std1 = new Student(); // create an object or an instance of the class Student
        std1.getAdmn( );
        try (Scanner scanner = new Scanner(System.in)) {
            String name = scanner.nextLine();
            System.out.println("Name: " + name);
        }
    }
}
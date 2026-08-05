package trial;
import java.util.*;

public class pratical {

    static class person {
        String name = "";
        int age;

        void see() {
            System.out.println("Name is: " + name);
            System.out.println("Age is: " + age);
        }
    }

    static class Child extends person {
        int Employee_id;

        void id() {
            System.out.println("Employee id is: " + Employee_id);
        }
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        Child p = new Child();

        System.out.print("Enter name: ");
        p.name = sc.nextLine();

        System.out.print("Enter age: ");
        p.age = sc.nextInt();

        System.out.print("Enter Employee ID: ");
        p.Employee_id = sc.nextInt();

        System.out.println();
        p.see();
        p.id();

        sc.close();
    }
}

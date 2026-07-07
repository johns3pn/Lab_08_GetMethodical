import java.util.Scanner;

public class DevTest {

    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        String name;

        name = SafeInput.getNonZeroLenString(in,"Enter your name");

        System.out.println();

        System.out.println("Hello " + name);

        Scanner in = new Scanner(System.in);

        int age;

        age = SafeInput.getInt(in,"Enter your age");

        System.out.println();

        System.out.println("Age = " + age);

        Scanner in = new Scanner(System.in);

        double salary;

        salary = SafeInput.getDouble(in,"Enter your salary");

        System.out.println();

        System.out.println("Salary = " + salary);

        Scanner in = new Scanner(System.in);

        int age;

        age = SafeInput.getRangedInt(in,"Enter your age",18,65);

        System.out.println();

        System.out.println("Age = " + age);

        Scanner in = new Scanner(System.in);

        double price;

        price = SafeInput.getRangedDouble(in,"Enter item price",0.50,10.00);

        System.out.println();

        System.out.println("Price = $" + price);

        Scanner in = new Scanner(System.in);

        boolean answer;

        answer = SafeInput.getYNConfirm(in,"Continue");

        System.out.println();

        System.out.println("Returned Value = " + answer);


        Scanner in = new Scanner(System.in);

        String ssn;

        ssn = SafeInput.getRegExString(
                in,
                "Enter SSN",
                "^\\d{3}-\\d{2}-\\d{4}$");

        System.out.println();

        System.out.println("SSN = " + ssn);

    }

}

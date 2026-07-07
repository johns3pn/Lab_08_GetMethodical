import java.util.Scanner;

public class Reggie
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        String ssn;
        String studentID;
        String menuChoice;

        ssn = SafeInput.getRegExString(
                in,
                "Enter SSN (###-##-####)",
                "^\\d{3}-\\d{2}-\\d{4}$");

        studentID = SafeInput.getRegExString(
                in,
                "Enter UC Student M Number",
                "^(M|m)\\d{5}$");

        menuChoice = SafeInput.getRegExString(
                in,
                "Enter Menu Choice (O,S,V,Q)",
                "^[OoSsVvQq]$");

        System.out.println();

        System.out.println("SSN: " + ssn);
        System.out.println("Student ID: " + studentID);
        System.out.println("Menu Choice: " + menuChoice);
    }
}

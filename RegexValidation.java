package regexInputValidation;

import java.util.Scanner;
import java.util.regex.Pattern;

public class RegexValidation {

    static boolean validate(String input, String regex) {
        return Pattern.matches(regex, input);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice = 0;

        do {
            try {
                System.out.println("\n----- INPUT VALIDATION MENU -----");
                System.out.println("1. Validate Mobile Number");
                System.out.println("2. Validate Email ID");
                System.out.println("3. Validate Username");
                System.out.println("4. Validate Password");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");

                choice = sc.nextInt();
                sc.nextLine(); // consume newline

                switch (choice) {

                    case 1:
                        System.out.print("Enter Mobile Number: ");
                        String mobile = sc.nextLine();

                        if (validate(mobile, "[6-9][0-9]{9}"))
                            System.out.println("Valid Mobile Number. Welcome!");
                        else
                            System.out.println("Invalid Mobile Number");
                        break;

                    case 2:
                        System.out.print("Enter Email ID: ");
                        String email = sc.nextLine();

                        if (validate(email, "^[A-Za-z0-9+_.-]+@(.+)$"))
                            System.out.println("Valid Email ID. Welcome!");
                        else
                            System.out.println("Invalid Email ID");
                        break;

                    case 3:
                        System.out.print("Enter Username: ");
                        String username = sc.nextLine();

                        if (validate(username, "^[A-Za-z0-9]{5,}$"))
                            System.out.println("Valid Username. Welcome!");
                        else
                            System.out.println("Invalid Username");
                        break;

                    case 4:
                        System.out.print("Enter Password: ");
                        String password = sc.nextLine();

                        if (validate(password, "(?=.*[A-Z])(?=.*[0-9]).{6,}"))
                            System.out.println("Valid Password. Welcome!");
                        else
                            System.out.println("Invalid Password");
                        break;

                    case 5:
                        System.out.println("Exiting Program...");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }

            } catch (Exception e) {
                System.out.println("Error: Invalid Input");
                sc.nextLine(); // clear buffer
            }

        } while (choice != 5);

        sc.close();
    }
}

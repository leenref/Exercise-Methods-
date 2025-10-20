import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scan =new Scanner(System.in);
        int i=0;

//        1 - Write a Java method to find the smallest number among three
//        numbers.
//                Test Data:
//        Input the first number: 25
//        Input the Second number: 37
//        Input the third number: 29
//        Expected Output:
//        The smallest value is 25.0

        System.out.print("Enter the number of values: ");
        int count = scan.nextInt();

        double smallest = Double.MAX_VALUE;

        for ( i = 1; i <= count; i++) {
            System.out.printf("Input number %d: ", i);
            double number = scan.nextDouble();
            smallest = smallestNum(smallest, number);
        }
        System.out.println("The smallest value is: "+ smallest);




//        2 - Write a Java method that check if the entered number is negative or
//        positive or zero.
        System.out.println("Enter a number: ");
        int num = scan.nextInt();
        scan.nextLine();
        evenOrOdd(num);




//        3 - Write a Java method to check whether a string is a valid password.
//        Password rules:
//        A password must have at least ten characters. A
//        password consists of only letters and digits. A
//        password must contain at least two digits.
//                Expected Output:
//        1. A password must have at least eight characters.
//        2. A password consists of only letters and digits.
//        3. A password must contain at least two digits
//        Input a password (You are agreeing to the above Terms and
//                Conditions.):
//        abcd1234
//        Password is valid: abcd1234

        System.out.println("1. A password must have at least eight characters.\n" +
                "2. A password consists of only letters and digits.\n" +
                "3. A password must contain at least two digits \n " +
                "Input a password (You are agreeing to the above Terms and Conditions.): ");
        String password = scan.nextLine();

        if (isValidPassword(password)) {
            System.out.printf("Password is valid: %s\n", password);
        } else {
            System.out.println("Password is invalid.");
        }
    }

    public static boolean isValidPassword(String password) {
        if (password.length() < 8) {
            return false;
        }

        int digitCount = 0;

        for (char c : password.toCharArray()) {
            if (!Character.isLetterOrDigit(c)) {
                return false;
            }
            if (Character.isDigit(c)) {
                digitCount++;
            }
        }
        return digitCount >= 2;
    }


    public static void evenOrOdd(int num) {
        if(num%2 == 0){
            System.out.println("Even number");
        }else {
            System.out.println("Odd number");
        }
    }

    public static double smallestNum(double smallest, double number) {

        return (number < smallest) ? number : smallest;


    }
}
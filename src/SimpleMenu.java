import java.util.Scanner;

public class SimpleMenu {

    public static void simpMenu() {

        int operator;
        int result = 0;

        Scanner scanner = new Scanner(System.in);

    do{
        System.out.println("*******************************");
        System.out.println("* Menu:                       *");
        System.out.println("* 1. Add                      *");
        System.out.println("* 2. Subtract                 *");
        System.out.println("* 3. Multiply                 *");
        System.out.println("* 4. Divide                   *");
        System.out.println("* 5. Exit                     *");
        System.out.println("*******************************");

        System.out.print("Choose an option: ");
        operator = scanner.nextInt();

        if (operator != 5) {
                    System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();

        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();

        switch (operator) {
            case 1:
                result = num1 + num2;
                break;
            
            case 2:
                result = num1 - num2;
                break;

            case 3:
                result = num1 * num2;
                break;
            
            case 4:
                result = num1 / num2;
                break;

            case 5:
                break;

            default:
                System.out.println("Invalid operator selected");
                break;
        }
        if (operator >= 1 && operator <= 4) {
                System.out.println("Result: " + result);
        }

        }
        
    }
    while (operator != 5);

    scanner.close();

    }

        public static void main(String[] args) {
            simpMenu();
        }
}

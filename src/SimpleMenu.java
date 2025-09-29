import java.util.Scanner;

public class SimpleMenu {

    public static void simpMenu() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Menu:");
        System.out.println("1. Add");
        System.out.println("2. Subtract");
        System.out.println("3. Multiply");
        System.out.println("4. Divide");
        System.out.println("5. Exit");

        System.out.println("Choose an option:");
        char operator = scanner.next().charAt(0);

        System.out.println("Enter first number:");
        int num1 = scanner.nextInt();

        System.out.println("Enter second number:");
        int num2 = scanner.nextInt();

    scanner.close();

    }

        public static void main(String[] args) {
            simpMenu();
        }
}

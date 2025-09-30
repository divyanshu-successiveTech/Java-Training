import java.util.Scanner;

public class ScannerExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int num = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Enter a line of text: ");
        String line = scanner.nextLine();

        System.out.print("Enter a single word: ");
        String word = scanner.next();

        System.out.print("Enter a decimal number: ");
        double decimal = scanner.nextDouble();

        System.out.print("Enter true or false: ");
        boolean flag = scanner.nextBoolean();

        System.out.println("the entered values are:");
        System.out.println("Integer: " + num);
        System.out.println("Line: " + line);
        System.out.println("Word: " + word);
        System.out.println("Decimal: " + decimal);
        System.out.println("Boolean: " + flag);

        scanner.close();
    }
}

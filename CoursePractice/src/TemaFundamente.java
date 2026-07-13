import java.util.Scanner;
public class TemaFundamente {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Exercitiul 1 ---");
        System.out.print ("Enter name: ");
        String name = scanner.nextLine();

        System.out.print("Enter age:");
        int age = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Enter city:");
                String city = scanner.nextLine();

        System.out.println("\nHello " + name + "!");
        System.out.println("You are " + age + " years old.");
        System.out.println("You live in " + city + ".\n");


        System.out.println("---Exercitiul 2 ---");
        System.out.println("Enter first number: ");
        int num1 = scanner.nextInt();

        System.out.println("Enter second number: ");
        int num2 = scanner.nextInt();

        int sum = num1 + num2;
        int diff = num1 - num2;
        int prod = num1 * num2;
        int div = num1 / num2;

        System.out.println("Sum: " + sum);
        System.out.println("Difference: " + diff);
        System.out.println("Product: " + prod);
        System.out.println("Division: " + div + "\n");


        System.out.println("--- Exercitiul 3 ---");
        System.out.println("Enter temperature in Celsius: ");
        double celsius = scanner.nextDouble();

        double fahrenheit = celsius * 9 / 5 + 32;

        System.out.println("Temperature in Fahrenheit: " + fahrenheit);

        scanner.close();


    }

}

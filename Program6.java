
    import java.util.Scanner;

     public class Program6{
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter first number: ");
            int a = sc.nextInt();

            System.out.print("Enter second number: ");
            int b = sc.nextInt();

            System.out.println("Before Swaping: " + a + " " + b);

            a = a + b;
            b = a - b;
            a = a - b;

            System.out.println("After Swaping: " + a + " " + b);

        }
    }


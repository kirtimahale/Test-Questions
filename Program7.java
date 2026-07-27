
    import java.util.Scanner;

    public class Program7 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int total = 0;

            System.out.println("Enter marks of 5 subjects:");

            for (int i = 1; i <= 5; i++) {
                total += sc.nextInt();
            }

            double percentage = total / 5.0;

            System.out.println("Total = " + total);
            System.out.println("Percentage = " + percentage);

            if (percentage >= 35) {

                System.out.println("Pass");
            } else {
                System.out.println("Fail");
            }


        }
    }


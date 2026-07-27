import java.util.Scanner;

public class Program11{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double per = sc.nextDouble();

        if (per >= 90) {
            System.out.println("A+");
        }
        else if (per >= 80) {
            System.out.println("A");
        }
        else if (per >= 70) {
            System.out.println("B");
        }
        else if (per >= 60) {

            System.out.println("C");
        }
        else if (per >= 35) {
            System.out.println("D");
        }
        else {
            System.out.println("Fail");
        }


    }
}


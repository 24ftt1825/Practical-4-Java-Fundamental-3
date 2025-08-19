import java.util.Scanner;

public class PriceComparison {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("what is the cost of the first package?");
        double a = scan.nextDouble();
        System.out.println("how much does it weigh in grams?");
        double b = scan.nextDouble();
        System.out.println("what is the cost of the second package?");
        double c = scan.nextDouble();
        System.out.println("how much does it weigh in grams?");
        double d = scan.nextDouble();

        if (a / b < c / d) {
            System.out.println("it is worth to buy the first package.");
        } else {
            System.out.println("The second package is cheaper.");            
        }
        scan.close();
    }
}

import java.util.Scanner;

public class MoneyChanger {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("What currency do you want to convert to?\n1 for bnd\n2 for rm");
        double a = scan.nextDouble();
        if (a==1) {
            System.out.println("insert the amount changing");
            double b = scan.nextDouble();
            double c = b / 3;
            System.out.println("the change is: " + c + " bnd");
        } else {
            System.out.println("insert the amount changing");
            double b = scan.nextDouble();
            double c = b * 3;
            System.out.println("the change is: " + c + " rm");
            
        }
        scan.close();
    }
}
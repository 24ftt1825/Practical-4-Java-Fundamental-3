import java.util.Random;
import java.util.Scanner;

public class MathQuiz {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Random rand = new Random();
        int a = (int) rand.nextDouble(100);
        int b = (int) rand.nextDouble(100);
        System.out.println("random number 1: " + a);
        System.out.println("random number 2: " + b);
        System.out.println("What is " + a + " + " + b + "?");
        int answer = scan.nextInt();
        if (answer == a + b) {
            System.out.println("Correct!");
        } else {
            System.out.println("Incorrect. The correct answer is " + (a + b) + ".");
        }
        System.out.println("What is the modulus of these two numbers?");
        int ans = scan.nextInt();
        if (ans == a % b) {
            System.out.println("Correct!");
        } else {
            System.out.println("Incorrect. The correct answer is " + (a % b) + ".");
        }  
        scan.close();
    }
}
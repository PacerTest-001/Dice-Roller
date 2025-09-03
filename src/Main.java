import java.util.Random;
import java.util.Scanner;

public class Main {

    public static int CustomRandom(Random R, int min, int max) {
        return R.nextInt(max - min + 1) + min;
    }
    public static int askNumberQuestion(Scanner S, String Question) {
        System.out.println(Question);
        return Integer.parseInt(S.nextLine());
    }

    public static void main(String[] args) {
        Scanner MyScan = new Scanner(System.in);
        Random R = new Random();

        int RollAmount = askNumberQuestion(MyScan, "Enter Roll Amount: ");
        int Sides = askNumberQuestion(MyScan, "Enter Side Count: ");

        System.out.printf("Random Test%n");

        for (int i = 1; i <= RollAmount; i++) {
            System.out.printf("Rolled: %d Index: %d %n", CustomRandom(R, 1, Sides), i);
        }
    }
}
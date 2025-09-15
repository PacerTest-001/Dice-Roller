import java.util.Random;
import java.util.Scanner;
import java.util.Arrays;

public class Main {

    public static int CustomRandom(Random R, int min, int max) {
        return R.nextInt(max - min + 1) + min;
    }
    public static int askNumberQuestion(Scanner S, String Question) {
        System.out.println(Question);
        return Integer.parseInt(String.valueOf(S.nextInt()));
    }
    public static String askStringQuestion(Scanner S, String Question) {
        System.out.println(Question);
        return S.nextLine();
    }

    public static void main(String[] args) {
        Scanner MyScan = new Scanner(System.in);
        Random R = new Random();

        boolean Valid = true;

        System.out.printf("Random Test%n");

        while (Valid) {
            try {
                String Run = askStringQuestion(MyScan, "Run Program? y/n");
                System.out.println(Run);
                if (Run.equalsIgnoreCase("y")) {
                    int RollAmount = askNumberQuestion(MyScan, "Enter Roll Amount: ");

                    int Sides = askNumberQuestion(MyScan, "Enter Side Count: ");
                    MyScan.nextLine();
                    String Got = askStringQuestion(MyScan, "Method: highest, lowest, average, median, or none: ");

                    int[] dices = new int[RollAmount];
                    for (int i = 0; i < dices.length; i++) {
                        dices[i] = CustomRandom(R, 1, Sides);
                    }
                    System.out.println(Got);
                    if (Got.equalsIgnoreCase("none")) {
                        System.out.println(Arrays.toString(dices));
                    } else if (Got.equalsIgnoreCase("highest")) {
                        int CurrentHighest = 0;
                        int FoundRoll = 0;

                        for (int i = 0; i < dices.length; i++) {
                            int Val = dices[i];
                            if (Val > CurrentHighest) {
                                CurrentHighest = Val;
                                FoundRoll = i + 1;
                            }
                        }

                        System.out.printf("%nRoll: %d | Highest: %d%n", FoundRoll, CurrentHighest);
                    } else if (Got.equalsIgnoreCase("lowest")) {
                        int CurrentLowest = Sides + 1;
                        int FoundRoll = 0;

                        for (int i = 0; i < dices.length; i++) {
                            int Val = dices[i];
                            if (Val < CurrentLowest) {
                                CurrentLowest = Val;
                                FoundRoll = i + 1;
                            }
                        }

                        System.out.printf("%nRoll: %d | Lowest: %d%n", FoundRoll, CurrentLowest);
                    } else if (Got.equalsIgnoreCase("average")) {
                        float av;
                        float sum = 0;

                        for (int i = 0; i < dices.length; i++) {
                            sum += dices[i];
                        }

                        av = sum / (dices.length + 1);
                        System.out.printf("Average: %f%n", av);
                    } else if (Got.equalsIgnoreCase("median")) {
                        Arrays.sort(dices);

                        float median;
                        int n = dices.length;

                        if (n % 2 == 0) {
                            median = (float) ((dices[n/2 - 1] + dices[n/2]) / 2.0); // This part had a little AI assistance
                        } else {
                            median = dices[n/2];
                        }

                        System.out.printf("Median: %f%n", median);
                    }

//                    System.out.println(Got);
                    if (Got.equalsIgnoreCase("none") == false) {
                        String Last = askStringQuestion(MyScan, "Would you like to see the Array? : (y/n)");
                        if (Last.equalsIgnoreCase("y")) {
                            System.out.println(Arrays.toString(dices));
                        }
                    }

                } else {
                    Valid = false;
                }
            } catch (Exception e) {
                System.out.println("No No No Buddy, You need proper values here! 😈");
                e.printStackTrace();
            }
        }
    }
}
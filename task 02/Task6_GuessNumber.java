import java.util.Random;
import java.util.Scanner;

public class Task6_GuessNumber {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int NUMB = random.nextInt(100) + 1;
        int ATTE = 3;

        System.out.println("Я загадал число от 1 до 100. У вас " + ATTE + " попытки!");

        for (int ATTES = 1; ATTES <= ATTE; ATTES++) {
            System.out.print("Попытка " + ATTES + ": ");
            int guess = scanner.nextInt();

            if (guess == NUMB) {
                System.out.println("Поздравляю! Вы угадали число!");
                break;
            } else if (guess < NUMB) {
                System.out.println("Загаданное число БОЛЬШЕ");
            } else {
                System.out.println("Загаданное число МЕНЬШЕ");
            }

            if (ATTES == ATTE) {
                System.out.println("Попытки закончились! Загаданное число было: " + NUMB);
            }
        }

        scanner.close();
    }
}
import java.util.Scanner;

public class Task4_TaxCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите доход за месяц (SEK): ");
        double INC = scanner.nextDouble();

        double taRe;
        if (INC <= 18800) {
            taRe = 0.11;
        } else if (INC <= 468700) {
            taRe = 0.20;
        } else if (INC <= 675700) {
            taRe = 0.32;
        } else {
            taRe = 0.40;
        }

        double taxAM = INC * taRe;
        double Virty = INC - taxAM;

        System.out.printf("Доход: %.2f SEK\n", INC);
        System.out.printf("Налоговая ставка: %.0f%%\n", taRe * 100);
        System.out.printf("Сумма налога: %.2f SEK\n", taxAM);
        System.out.printf("Чистый доход: %.2f SEK\n", Virty);

        scanner.close();
    }
}
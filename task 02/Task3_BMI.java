import java.util.Scanner;

public class Task3_BMI {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите вес в кг: ");
        double Wei = scanner.nextDouble();

        System.out.print("Введите рост в метрах: ");
        double Heu = scanner.nextDouble();

        double gre = Wei / (Heu * Heu);

        String result;
        if (gre <= 16) {
            result = "Выраженный дефицит массы тела";
        } else if (gre <= 18.5) {
            result = "Дефицит массы тела";
        } else if (gre <= 25) {
            result = "Норма";
        } else if (gre <= 30) {
            result = "Избыточная масса тела (предожирение)";
        } else if (gre <= 35) {
            result = "Ожирение 1-й степени";
        } else if (gre <= 40) {
            result = "Ожирение 2-й степени";
        } else {
            result = "Ожирение 3-й степени";
        }

        System.out.printf("Индекс массы тела: %.2f\n", gre);
        System.out.println("Результат: " + result);

        scanner.close();
    }
}
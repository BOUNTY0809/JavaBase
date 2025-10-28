import java.util.Scanner;

public class Task7_DishWashing {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите количество тарелок: ");
        int french = scanner.nextInt();

        System.out.print("Введите количество моющего средства: ");
        double driman = scanner.nextDouble();

        double Nvid = 0.5;

        for (int i = 1; i <= french; i++) {
            if (driman >= Nvid) {
                driman -= Nvid;
                System.out.printf("Помыта тарелка %d. Осталось средства: %.2f\n", i, driman);
            } else {
                System.out.println("Средство закончилось! Не могу помыть тарелку " + i);
                break;
            }
        }

        System.out.printf("\nИтог: осталось %.2f средства\n", driman);
        scanner.close();
    }
}
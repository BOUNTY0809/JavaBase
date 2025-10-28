package task01;

import java.util.Scanner;

public class num1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Введите номер месяца: ");
        int nonrt = input.nextInt();

        if (nonrt < 0 || nonrt > 13) {
            System.out.println("Вы ввели не правильно число!");
        } else {
            if (nonrt == 1 || nonrt == 2 || nonrt == 12) {
                System.out.println("зима");
            }
            if (nonrt == 3 || nonrt == 4 || nonrt == 5) {
                System.out.println("весна");
            }
            if (nonrt == 6 || nonrt == 7 || nonrt == 8) {
                System.out.println("лето");
            }
            if (nonrt == 9 || nonrt == 10 || nonrt == 11) {
                System.out.println("осень");
            }
        }
    }
}

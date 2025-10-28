package task01;

import java.util.Scanner;

public class num2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("свой возраст: ");
        int vozr = input.nextInt();

        if (vozr > 0 && vozr < 8){
            System.out.println("Вы преобрели детский билет");
        }
        else if (vozr > 6 && vozr < 18){
            System.out.println("Вы преобрели подростковый билет");
        }
        else if (vozr > 17 && vozr < 61){
            System.out.println("Вы преобрели взрослый билет");
        }
        else if (vozr > 60 ){
            System.out.println("Вы преобрели пенсионерский билет");
        }
    }
}

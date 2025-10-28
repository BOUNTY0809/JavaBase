package task01;

import java.util.Random;

public class num3 {
    public static void main(String[] args) {
        Random random = new Random();
        int brent = random.nextInt(100);
        String rever;

        if (brent >= 90 ) {
            rever = "отлично";
        } else if (brent >= 60){
            rever = "хорошо";
        }else if (brent >= 40){
            rever = "удовлетворительно";
        }else {
            rever = "неудовлетворительно";
        }

        System.out.println("Балл: " + brent + ", - оценка: " + rever);
    }
}

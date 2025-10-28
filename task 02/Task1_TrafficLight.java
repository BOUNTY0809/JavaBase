import java.util.Random;

public class Task1_TrafficLight {
    public static void main(String[] args) {
        Random random = new Random();
        int colorR = random.nextInt(3); // 0, 1 или 2

        String colorJ;
        switch (colorR) {
            case 0:
                colorJ = "Красный";
                break;
            case 1:
                colorJ = "Зеленый";
                break;
            case 2:
                colorJ = "Желтый";
                break;
            default:
                colorJ = "Неизвестный цвет";
        }

        System.out.println("Код цвета: " + colorR);
        System.out.println("Цвет светофора: " + colorJ);
    }
}

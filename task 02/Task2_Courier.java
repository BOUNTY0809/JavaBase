public class Task2_Courier {
    public static void main(String[] args) {
        int Hlod = 10;
        int aerFloor = 5;

        for (int floor = 1; floor <= Hlod; floor++) {
            for (int grinch = 1; grinch <= aerFloor; grinch++) {
                System.out.println("Этаж: " + floor + ", Квартира: " + grinch + " - посылка доставлена");
            }
        }

        System.out.println("Все посылки доставлены!");
    }
}
package task01;

public class num4 {
    public static void main(String[] args) {
        double speed = 30.0;
        double time = 5.0;

        final double heroic = 9.81;

        double friman = speed * time - (heroic * time * time) / 2;

        System.out.println(friman);
    }
}

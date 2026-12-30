
import java.util.Scanner;

public class HotelRoomTariffCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char room = sc.next().charAt(0);
        int nights = sc.nextInt();
        String peak = sc.next();
        String weekend = sc.next();
        String breakfast = sc.next();

        double rate = 0;

        if (room == 'S') {
            rate = 2500;
        }
        else if (room == 'D') {
            rate = 4000;
        }
        else if (room == 'U') {
            rate = 7000;
        }

        if (peak.equalsIgnoreCase("Yes")) {
            rate = rate + (rate * 25 / 100); //main logic
        }

        if (weekend.equalsIgnoreCase("Yes")) {
            rate = rate + 500;  
        }

        if (breakfast.equalsIgnoreCase("Yes")) {
            rate = rate + 350;
        }

        double total = rate * nights;

        System.out.println("Nightly Rate : Rs " + rate);
        System.out.println(nights + "-Night Total: Rs " + total);

    }
}

import java.util.ArrayList;
/* MAIN CLASS */

public class Main {

    public static void main(String[] args) {

        ArrayList<Vehicle> myList = new ArrayList<>();

        PoliceCar police = new PoliceCar("Police Interceptor", 4, 220, 4, true);

        myList.add(police);

        police.drive();
        police.soundSiren();
        police.callBackup();
    }
}
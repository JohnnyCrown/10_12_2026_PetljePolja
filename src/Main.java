import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Napišite Java program koji na ekranu ispisuje pravokutnik sastavljen od zvjezdica (*) dimenzija 4 retka i 7 stupaca.

        Scanner sc = new Scanner(System.in);

        System.out.println("Unesi broj redaka:");
        int red = sc.nextInt();

        System.out.println("Unesi broj stupaca:");
        int stupac = sc.nextInt();

        // vanjska petlja koja ispisuje retke/kontrolira u kojem se retku nalazimo
        for (int i = 1; i <= red; i++){

            // unutarnja petlja koja ispisuje zvjezdice u retku
            for (int j = 1; j <= stupac; j++) {
                System.out.print("*");
            }

            System.out.println();
        }

        // DZ: Napišite Java program koji na ekranu ispisuje pravokutnik sastavljen od zvjezdica (*) i ljestvi (#) dimenzija X retka i Y stupaca.
        /*
         *****
         #####
         *****
         #####
         * */

        System.out.println();
        System.out.println("*****DZ*****");
        System.out.println();

        int row = 4;
        int column = 4;

        for (int i = 1; i <= row; i++){
            for (int j = 1; j <= column; j++) {
                if (i % 2 == 0){
                    System.out.print("#");
                } else {
                    System.out.print("*");
                }
            }

            System.out.println();
        }

        // Zadatak: Napišite program koji ispisuje sve Armstrongove brojeve manje od 10000. Armstrongovi brojevi su brojevi koji su jednaki sumi kubova svojih znamenaka.
        // Npr. 153 je Armstrongov broj jer vrijedi 153=13+53+33

        System.out.println();
        System.out.println("*****Armstrongovi brojevi*****");
        System.out.println();

        List<Integer> armstrongoviBrojevi = new ArrayList<>();

        for (int i = 0; i < 10000; i++) {
            int broj = i;
            int znamenka = i;
            int zbroj = 0;

            while (znamenka > 0) {
                int ostatak = znamenka % 10;

                int kvadrirani = (int)Math.pow(ostatak, 3);

                zbroj += kvadrirani;

                znamenka /= 10;
            }

            if (zbroj == broj) {
                armstrongoviBrojevi.add(broj);
            }
        }

        for (Integer i : armstrongoviBrojevi) {
            System.out.println("Armstrongov broj: " + i);
        }
    }
}
import java.util.Arrays;
import java.util.Scanner;

public class JavaPolja {
    public static void main(String[] args) {
        int[] brojevi = new int[5];

        brojevi[0] = 11;
        brojevi[1] = 22;
        brojevi[2] = 33;
        brojevi[3] = 44;
        brojevi[4] = 55;

        System.out.println();
        System.out.println("***Ispis sadrzaja kolekcije/polja***");
        System.out.println();

        for (int i : brojevi) {
            System.out.println(i);
        }

        // primjeri polja
        int[] poljeCijelihBrojeva = new int[] { 2, 4, 6, 8, 10 };
        int[] poljeCijelihBrojeva1 = { 23, 4, 16, 68, 105 };

        System.out.println();
        System.out.println("***Ispis pojedinih indexa polja***");
        System.out.println();

        System.out.println("index 2= " + poljeCijelihBrojeva[2]);
        System.out.println("index 4= " + poljeCijelihBrojeva1[4]);

        System.out.println();
        System.out.println("***Ispis velicine polja***");
        System.out.println();

        System.out.println("Velicina polja= " + poljeCijelihBrojeva.length);

        System.out.println();
        System.out.println("***Sortiranje polja***");
        System.out.println();

        Arrays.sort(poljeCijelihBrojeva1);

        for (int i : poljeCijelihBrojeva1) {
            System.out.println(i);
        }

        System.out.println();
        System.out.println("***Ispis unatrag***");
        System.out.println();

        for (int i = poljeCijelihBrojeva.length - 1; i >= 0 ; i--) {
            System.out.println(poljeCijelihBrojeva[i]);
        }

        System.out.println();
        System.out.println("***Ispis fill metode***");
        System.out.println();

        Arrays.fill(poljeCijelihBrojeva, 3);

        for (int i : poljeCijelihBrojeva) {
            System.out.println(i);
        }

        // DZ Napišite program koji traži unos 7 vrijednosti godina, pohraniti vrijednosti u polje i nakon toga ispisuje jesu li te godine prijestupne ili ne.
        // Godina je prijestupna ako je djeljiva sa 4, nije djeljiva sa 100, osim ako je djeljiva sa 400.

        System.out.println();
        System.out.println("***DZ***");
        System.out.println();

        Scanner sc = new Scanner(System.in);
        int brojUnosaGodina = 7;
        int[] uneseneGodine = new int[brojUnosaGodina];

        for (int i = 0; i < brojUnosaGodina; i++) {
            System.out.println("Unesite godinu:");
            uneseneGodine[i] = (Integer.parseInt(sc.next()));
        }

        for (Integer godina : uneseneGodine) {
            System.out.printf(jelPrijestupna(godina) ? "Godina %d je prijestupna godina\n" : "Godina %d nije prijestupna\n", godina);
        }
    }

    private static Boolean jelPrijestupna(int godina) {
        return  ((godina % 4 == 0 && godina % 100 != 0) || (godina % 400 == 0));
    }

}

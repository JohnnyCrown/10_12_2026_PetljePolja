import java.util.Arrays;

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
    }
}

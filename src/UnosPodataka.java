import java.util.Scanner;

public class UnosPodataka {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Unesi prvi broj:");
        int a = Integer.parseInt(sc.nextLine());

        System.out.println("Unesi drugi broj:");
        int b = Integer.parseInt(sc.nextLine());

        // Unesi 2 broja, veci od unesenih brojeva zapisi u vaijablu c i ispisi vrijednost varijable c
        int c;

//        if (a > b){
//            c = a;
//        } else  {
//            c = b;
//        }

        // Koristenje ternarnog operatora ? ako je uvjet (a>b) zadovoljen vrijednost a se zapisuje u varijablu c inace se zapisuje vrijednost b
        c = (a > b) ? a : b;

        System.out.println("Varijabla c ima vrijednost " + c);
    }
}

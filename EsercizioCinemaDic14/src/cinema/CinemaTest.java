package cinema;

import java.util.Scanner;

public class CinemaTest {

    public static void main(String[] args) {

        // Istanzio il cinema e lo Scanner.
        Cinema mioCinema = new Cinema();
        Scanner input = new Scanner(System.in);

        int numeroInserito = 0;

        // Richiedo il numero degli spettatori fino a ottenere un valore valido.
        do {

            System.out.print("Inserisci il numero di spettatori: ");
            numeroInserito = input.nextInt();

            mioCinema.setNumeroSpettatori(numeroInserito);

        } while (numeroInserito != mioCinema.getNumeroSpettatori());

        // Stampo il riepilogo finale.
        mioCinema.stampaRiepilogo();
    }
}
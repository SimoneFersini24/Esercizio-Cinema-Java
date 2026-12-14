package cinema;

public class Cinema {

    // Dichiarazione degli attributi privati.
    private final int POSTI_PER_ZONA = 100;
    private int numeroSpettatori = 0;

    // 0 = centro, 1 = sinistra, 2 = destra.
    private int[][] posti = new int[3][POSTI_PER_ZONA];

    // Setter per controllare e impostare il numero di spettatori.
    public void setNumeroSpettatori(int numeroSpettatori) {

        if (numeroSpettatori >= 0 && numeroSpettatori <= 300) {
            this.numeroSpettatori = numeroSpettatori;
            assegnaBiglietti();
        } else {
            System.out.println("Inserire un numero da 0 a 300.");
        }
    }

    // Getter per restituire il numero degli spettatori.
    public int getNumeroSpettatori() {
        return numeroSpettatori;
    }

    // Generazione e assegnazione dei biglietti.
    private void assegnaBiglietti() {

        posti = new int[3][POSTI_PER_ZONA];

        for (int biglietto = 1; biglietto <= numeroSpettatori; biglietto++) {

            int zona = (biglietto - 1) % 3;
            int posto = (biglietto - 1) / 3;

            posti[zona][posto] = biglietto;
        }
    }

    // Stampa dei biglietti di una zona e conteggio dei posti occupati.
    private int stampaZona(String nome, int zona) {

        int occupati = 0;

        System.out.print("Zona " + nome + ": ");

        for (int i = 0; i < POSTI_PER_ZONA; i++) {

            if (posti[zona][i] != 0) {
                System.out.print(posti[zona][i] + " ");
                occupati++;
            }
        }

        System.out.println();

        return occupati;
    }

    // Stampa del riepilogo finale.
    public void stampaRiepilogo() {

        int sinistra = stampaZona("sinistra", 1);
        int centro = stampaZona("centrale", 0);
        int destra = stampaZona("destra", 2);

        System.out.println("Assegnati " + sinistra + " posti a sinistra, "
                + centro + " posti al centro, "
                + destra + " posti a destra;");

        System.out.println("Totale " + numeroSpettatori + " spettatori.");
    }
}
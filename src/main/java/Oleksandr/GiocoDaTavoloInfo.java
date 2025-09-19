package Oleksandr;

final class GiocoDaTavolo extends Giochi {
    private static int numeroGiocatori = 0;      // 2..10
    private final int durataMediaMinuti;    // >0

    public GiocoDaTavolo(int id, String titolo, int annoPubblicazione, double prezzo,
                         int numeroGiocatori, int durataMediaMinuti) {
        super(id, titolo, annoPubblicazione, prezzo);
        if (numeroGiocatori < 2 || numeroGiocatori > 10)
            throw new IllegalArgumentException("Numero giocatori fuori range (2..10).");
        if (durataMediaMinuti <= 0)
            throw new IllegalArgumentException("Durata media non valida.");
        this.numeroGiocatori = numeroGiocatori;
        this.durataMediaMinuti = durataMediaMinuti;
    }

    public static int getNumeroGiocatori() { return numeroGiocatori; }
    public int getDurataMediaMinuti() { return durataMediaMinuti; }

    @Override
    public String toString() {
        return super.toString() + " [giocatori=%d, durata media=%d min]"
                .formatted(numeroGiocatori, durataMediaMinuti);
    }

    public static int getNumeroGiocatori(Giochi giochi) {
        return 0;
    }
}

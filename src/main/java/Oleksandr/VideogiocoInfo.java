package Oleksandr;

final class Videogioco extends Giochi {
    private final String piattaforma;
    private final double durataOre;
    private final Genere genere;

    public Videogioco(int id, String titolo, int annoPubblicazione, double prezzo,
                      String piattaforma, double durataOre, Genere genere) {
        super(id, titolo, annoPubblicazione, prezzo);
        if (piattaforma == null || piattaforma.isBlank()) throw new IllegalArgumentException("Piattaforma mancante.");
        if (durataOre <= 0) throw new IllegalArgumentException("Durata non valida.");
        this.piattaforma = piattaforma;
        this.durataOre = durataOre;
        this.genere = genere;
    }

    public String getPiattaforma() { return piattaforma; }
    public double getDurataOre() { return durataOre; }
    public Genere getGenere() { return genere; }

    @Override
    public String toString() {
        return super.toString() + " [piattaforma=%s, durata=%.1f ore, genere=%s]"
                .formatted(piattaforma, durataOre, genere);
    }
}

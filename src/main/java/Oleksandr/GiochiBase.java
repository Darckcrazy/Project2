package Oleksandr;

import java.util.Objects;

abstract class Giochi {
    private final int id;
    private final String titolo;
    private final int annoPubblicazione;
    private final double prezzo;

    protected Giochi(int id, String titolo, int annoPubblicazione, double prezzo) {
        if (id < 0) throw new IllegalArgumentException("ID negativo.");
        this.id = id;
        this.titolo = Objects.requireNonNull(titolo);
        this.annoPubblicazione = annoPubblicazione;
        if (prezzo <= 0) throw new IllegalArgumentException("Prezzo non valido.");
        this.prezzo = prezzo;
    }

    public int getId() { return id; }
    public String getTitolo() { return titolo; }
    public int getAnnoPubblicazione() { return annoPubblicazione; }
    public double getPrezzo() { return prezzo; }

    @Override
    public String toString() {
        return "%s{id=%d, titolo='%s', anno=%d, prezzo=%.2f}"
                .formatted(getClass().getSimpleName(), id, titolo, annoPubblicazione, prezzo);
    }
}

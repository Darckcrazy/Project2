package Oleksandr;

enum Genere {
    AZIONE, AVVENTURA, RPG, STRATEGIA, SPORT, CORSE, PUZZLE, SHOOTER, HORROR, SIMULAZIONE;

    public static Genere from(String s) {
        try {
            return Genere.valueOf(s.trim().toUpperCase());
        } catch (Exception e) {
            throw new IllegalArgumentException("Genere non valido.");
        }
    }

    public static String listaGeneri() {
        Genere[] v = values();
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < v.length; i++) {
            sb.append(v[i].name());
            if (i < v.length - 1) sb.append(", ");
        }
        return sb.append("]").toString();
    }
}

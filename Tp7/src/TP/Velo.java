package TP;
public class Velo extends Materiel {
    private int nombreVitesses;
    public Velo(int id, String marque,
                double prixLocation, int nombreVitesses) {
        super(id, marque, prixLocation);
        this.nombreVitesses = nombreVitesses;
    }
}


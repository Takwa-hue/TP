package TP;
public class Materiel {
    private int id;
    private String marque;
    private double prixLocation;
    private boolean disponible;
    public Materiel(int id, String marque, double prixLocation) {
        this.id = id;
        this.marque = marque;
        this.prixLocation = prixLocation;
        this.disponible = true;
    }
    public int getId() {
        return id;
    }
    public String getMarque() {
        return marque;
    }
    public double getPrixLocation() {
        return prixLocation;
    }
    public void setPrixLocation(double prix) {
        if (prix >= 0) {
            prixLocation = prix;
        }
    }

    public boolean isDisponible() {
        return disponible;
    }
    public void louer() {
        disponible = false;
    }
    public void retourner() {
        disponible = true;
    }
    public String toString() {
        return "ID : " + id +
               " | Marque : " + marque +
               " | Prix : " + prixLocation +
               " | Disponible : " + disponible;
    }
}

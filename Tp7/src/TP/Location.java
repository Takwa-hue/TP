
package TP;

public class Location {

    private Client client;
    private Materiel materiel;
    private int jours;

    public Location(Client client, Materiel materiel, int jours) {
        this.client = client;
        this.materiel = materiel;
        this.jours = jours;
    }

    public Client getClient() {
        return client;
    }

    public Materiel getMateriel() {
        return materiel;
    }

    public int getJours() {
        return jours;
    }
}

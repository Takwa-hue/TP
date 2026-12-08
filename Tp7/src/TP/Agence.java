package TP ;
import java.util.ArrayList;
public class Agence {
    private ArrayList<Materiel> parc = new ArrayList<>();
    private ArrayList<Location> locations = new ArrayList<>();
    public void ajouter(Materiel e) { parc.add(e); }
    public void afficherDisponibles() {
        for (Materiel e : parc)
            if (e.isDisponible()) System.out.println(e);
    }
    public Materiel rechercher(String marque) { // ou par id, type...
        for (Materiel e : parc)
            if (e.getMarque().equalsIgnoreCase(marque)) return e;
        return null;
    }
    public void modifierPrix(int id, double nouveauPrix) {
        for (Materiel e : parc) {
            if (e.getId() == id) {
                e.setPrixLocation(nouveauPrix);
            }
        }
    }

    public void supprimer(int id) {
        parc.removeIf(e -> e.getId() == id);}
    

        public void louer(Client c, Materiel e, int jours) {
        if (e.isDisponible()) {
            e.louer(); // disponible = false
            locations.add(new Location(c, e, jours));
        }
    }

    public void retour(Materiel e) {
        e.retourner();
    } // disponible = true
}


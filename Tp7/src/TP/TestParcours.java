package TP ;
public class TestParcours {
    public static void main(String[] args) {
        Parcours p1 = new Parcours("Médina", "Mahdia", 90);
        Parcours p2 = new Parcours("Plage", "Monastir", 60);
        ParcoursGuide pg = new ParcoursGuide("Amphithéâtre", "El Jem", 120, "Sami");
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(pg);
        p1.setDuree(100);
        System.out.println(p1);
    }
}
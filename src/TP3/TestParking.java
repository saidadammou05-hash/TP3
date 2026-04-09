package TP3;

public class TestParking {
    public static void main(String[] args) {

        Vehicule[] v = new Vehicule[4];
        v[0] = new Voiture("A123", "Toyota", 4);
        v[1] = new Voiture("B456", "Renault", 5);
        v[2] = new Moto("C789", "Yamaha", true);
        v[3] = new Camion("D111", "Volvo", 100);

        for (Vehicule veh : v) {
            veh.stationner();
            veh.afficher();
            System.out.println("Fin d'affichage du véhicule");
        }

        System.out.println("Afficher uniquement les véhicules de type voiture");

        for (Vehicule veh : v) {
            if (veh instanceof Voiture) {
                veh.afficher();
            }
        }
            Vehicule x = new Moto("11C22", "Yamaha", true);

            if (x instanceof Voiture) {
                Voiture v1 = (Voiture) x;
            }

        System.out.println("Downcasting réussi !");
    }
}
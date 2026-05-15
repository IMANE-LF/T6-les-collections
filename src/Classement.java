

import java.util.TreeMap;

public class Classement {

    public static void main(String[] args) {

        TreeMap<Integer, String> etudiants = new TreeMap<>();

        etudiants.put(101, "Ahmed");
        etudiants.put(120, "Douaa");
        etudiants.put(99, "Aya");
        etudiants.put(150, "Salma");

        // Affichage trié
        System.out.println("Liste triée :");
        System.out.println(etudiants);

        // Premier et dernier
        System.out.println("\nPremier : "
                + etudiants.firstEntry());

        System.out.println("Dernier : "
                + etudiants.lastEntry());

        // Numéro > 100
        System.out.println("\nEtudiants > 100 :");

        for (Integer key : etudiants.tailMap(101).keySet()) {
            System.out.println(key + " : " + etudiants.get(key));
        }
    }
}
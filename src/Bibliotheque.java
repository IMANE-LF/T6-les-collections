
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class Bibliotheque {

    public static void main(String[] args) {

        // ArrayList livres
        ArrayList<Livre> livres = new ArrayList<>();

        livres.add(new Livre("A1",
                "Anglais", "Ahmed", 2020));

        livres.add(new Livre("B2",
                "Math", "Aya", 2021));

        // HashSet catégories
        HashSet<String> categories = new HashSet<>();

        categories.add("Programmation");
        categories.add("Informatique");

        // HashMap emprunts
        HashMap<String, String> emprunts =
                new HashMap<>();

        emprunts.put("Ali", "SVT");

        // Afficher livres
        System.out.println("Livres disponibles :");

        for (Livre l : livres) {
            System.out.println(l);
        }

        // Recherche
        System.out.println("\nRecherche du livre SVT :");

        for (Livre l : livres) {
            if (l.titre.equals("SVT")) {
                System.out.println(l);
            }
        }

        // Suppression
        livres.removeIf(l -> l.isbn.equals("B2"));

        // Rapport final
        System.out.println("\nRapport final :");

        System.out.println("Nombre de livres : "
                + livres.size());

        System.out.println("Catégories : "
                + categories);

        System.out.println("Emprunts : "
                + emprunts);
    }
}


import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class GestionEtudiant {

    public static void main(String[] args) {

        ArrayList<Etudiant> liste = new ArrayList<>();

        // Ajouter 5 étudiants
        liste.add(new Etudiant(1, "Salma", 17.0));
        liste.add(new Etudiant(2, "Ahmed", 15.5));
        liste.add(new Etudiant(3, "Douae", 14.0));
        liste.add(new Etudiant(4, "Amine", 18.5));
        liste.add(new Etudiant(5, "Aya", 12.0));

        // Afficher tous les étudiants
        System.out.println("Liste des étudiants :");
        for (Etudiant e : liste) {
            System.out.println(e);
        }

        // Rechercher par nom
        System.out.println("\nRecherche de Sara :");
        for (Etudiant e : liste) {
            if (e.nom.equals("Sara")) {
                System.out.println(e);
            }
        }

        // Supprimer par id
        int idSupp = 3;

        liste.removeIf(e -> e.id == idSupp);

        System.out.println("\nAprès suppression :");
        for (Etudiant e : liste) {
            System.out.println(e);
        }

        // Trier par moyenne croissante
        Collections.sort(liste, Comparator.comparingDouble(e -> e.moyenne));

        System.out.println("\nTri par moyenne :");
        for (Etudiant e : liste) {
            System.out.println(e);
        }

        // Meilleure moyenne
        Etudiant meilleur = Collections.max(
                liste,
                Comparator.comparingDouble(e -> e.moyenne)
        );

        System.out.println("\nMeilleur étudiant :");
        System.out.println(meilleur);
    }
}

import java.util.HashMap;

public class GestionNotes {

    public static void main(String[] args) {

        HashMap<String, Double> notes = new HashMap<>();

        // Ajouter étudiants
        notes.put( "Ahmed", 16.5);
        notes.put( "Aya", 12.0);
        notes.put( "Douae", 14.0);

        // Afficher notes
        System.out.println("Liste des notes :");
        for (String nom : notes.keySet()) {
            System.out.println(nom + " : " + notes.get(nom));
        }

        // Rechercher note
        System.out.println("\nNote de Aya : " + notes.get("Aya"));

        // Modifier note
        notes.put("Ahmed", 15.5);

        // Supprimer étudiant
        notes.remove("Aya");

        // Moyenne générale
        double somme = 0;

        for (double n : notes.values()) {
            somme += n;
        }

        double moyenne = somme / notes.size();

        System.out.println("\nMoyenne générale : " + moyenne);
    }
}

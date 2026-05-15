
import java.util.HashSet;
import java.util.TreeSet;

public class GestionMatiéres {

    public static void main(String[] args) {

        HashSet<String> matieres = new HashSet<>();

        // Ajouter matières
        matieres.add("SVT");
        matieres.add("Math");
        matieres.add("Physique");
        matieres.add("Anglais");

        // Affichage
        System.out.println("HashSet :");
        for (String m : matieres) {
            System.out.println(m);
        }

        // Copier vers TreeSet
        TreeSet<String> trie = new TreeSet<>(matieres);

        System.out.println("\nTreeSet trié :");
        for (String m : trie) {
            System.out.println(m);
        }
    }
}

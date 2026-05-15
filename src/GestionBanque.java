
import java.util.LinkedList;

public class GestionBanque {

    public static void main(String[] args) {

        LinkedList<Client> file = new LinkedList<>();

        // Ajouter clients
        file.add(new Client(1, "Ahmed"));
        file.add(new Client(2, "Hiba"));
        file.add(new Client(3, "Malak"));

        // Afficher file
        System.out.println("File d'attente :");
        for (Client c : file) {
            System.out.println(c);
        }

        // Servir premier client
        Client servi = file.poll();

        System.out.println("\nClient servi : " + servi);

        // Ajouter nouveau client
        file.add(new Client(4, "Lina"));

        // Afficher tête de file
        System.out.println("\nTête de file : " + file.peek());

        // Affichage final
        System.out.println("\nNouvelle file :");
        for (Client c : file) {
            System.out.println(c);
        }
    }
}

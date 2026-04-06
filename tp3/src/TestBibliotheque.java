public class TestBibliotheque {
    public static void main(String[] args) {

        try {
            Bibliotheque b = new Bibliotheque(10);
            System.out.println("Stock initial : " + b.getStock());

            b.emprunter(3);
            System.out.println("Stock après emprunt : " + b.getStock());

            // باش تعمل erreurss
            b.emprunter(20);

        } catch (Bibliotheque.LivreInvalidException | Bibliotheque.StockInsuffisantException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        // test stock invalide
        try {
            Bibliotheque b2 = new Bibliotheque(-5);
        } catch (Bibliotheque.LivreInvalidException e) {
            System.out.println("Erreur création : " + e.getMessage());
        }
    }
}
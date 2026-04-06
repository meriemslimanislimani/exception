public class Bibliotheque {

    private int stock;


    public static class LivreInvalidException extends Exception {
        public LivreInvalidException(int stock) {
            super("Stock invalide : " + stock);
        }
    }


    public static class StockInsuffisantException extends Exception {
        public StockInsuffisantException(int quantite) {
            super("Stock insuffisant : " + quantite);
        }
    }


    public Bibliotheque(int stock) throws LivreInvalidException {
        if (stock < 0) {
            throw new LivreInvalidException(stock);
        }
        this.stock = stock;
    }


    public void emprunter(int quantite) throws StockInsuffisantException {
        if (quantite > stock) {
            throw new StockInsuffisantException(quantite);
        }
        stock -= quantite;
    }


    public int getStock() {
        return stock;
    }
}

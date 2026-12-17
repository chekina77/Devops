public class Stock {
    private int quantite;

    public void entrer(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("La quantité doit être positive");
        }
        quantite += n;
    }

    public void sortir(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("La quantité doit être positive");
        }
        if (n > quantite) {
            throw new IllegalArgumentException("stock insuffisant");
        }
        quantite -= n;
    }

    public int quantite() {
        return quantite;
    }
}
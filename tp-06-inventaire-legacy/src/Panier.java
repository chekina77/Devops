
public class Panier {
    private double total;
    private double tauxTva = 0.20;

    public void ajouter(double prixHt) {
        if (prixHt <= 0) {
            throw new IllegalArgumentException("Le prix doit être positif");
        }
        total += prixHt;
    }

    public void definirTauxTva(double taux) {
        if (taux < 0) {
            throw new IllegalArgumentException("Le taux de TVA ne peut pas être négatif");
        }
        tauxTva = taux;
    }

    public double totalTtc() {
        return total * (1 + tauxTva);
    }

    public static void main(String[] args) {
        Panier panier = new Panier();
        panier.ajouter(10.0);
        panier.ajouter(5.5);
        System.out.println(panier.totalTtc());
    }
}

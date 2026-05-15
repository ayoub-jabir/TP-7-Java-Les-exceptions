package partie_1_2_3_4;

public class ShopExpress {

    // PARTIE 1
    public double effectuerPaiement(double montant, double solde) throws Exception {
        if (montant <= 0) throw new Exception("Montant doit être positif.");
        if (montant > solde) throw new Exception("Solde insuffisant.");
        return solde - montant;
    }

    // PARTIE 2 
    public double lireMontantLocal(String valeur) {
        try {
            double montant = Double.parseDouble(valeur);
            if (montant < 0) throw new Exception("Montant négatif.");
            return montant;
        } catch (NumberFormatException e) {
            System.out.println("[Interne] Erreur : Format numérique invalide.");
            return 0.0;
        } catch (Exception e) {
            System.out.println("[Interne] Erreur : " + e.getMessage());
            return 0.0;
        }
    }

    // PARTIE 3 
    public double lireMontantPropag(String valeur) throws Exception {
        double montant = Double.parseDouble(valeur);
        if (montant < 0) throw new Exception("Valeur négative interdite.");
        return montant;
    }

    // PARTIE 4 
    public double lireTransaction(double[] tab, int index) {
        return tab[index];
    }
}
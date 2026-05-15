package partie_1_2_3_4;
public class Main {
    public static void main(String[] args) {
        ShopExpress shop = new ShopExpress();
        // TEST PARTIE 1 
        System.out.println("TEST PAIEMENT ");
        try {
            shop.effectuerPaiement(500, 200);
        } catch (Exception e) {
            System.out.println("Erreur capturée : " + e.getMessage());
        } finally {
            System.out.println("Fin de la transaction.");
        }
        //  TEST PARTIE 2 
        System.out.println("\n TEST LECTURE LOCALE ");
        double m1 = shop.lireMontantLocal("TexteInvalide");
        System.out.println("Résultat (valeur par défaut) : " + m1);

        // TEST PARTIE 3 
        System.out.println("\n TEST PROPAGATION ");
        try {
            shop.lireMontantPropag("-50");
        } catch (Exception e) {
            System.out.println("Erreur propagée jusqu'au Main : " + e.getMessage());
        }

        //  TEST PARTIE 4 
        System.out.println("\n TEST TABLEAU ");
        try {
            double[] t = {10.0, 20.0};
            shop.lireTransaction(t, 5);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erreur : L'indice n'existe pas dans le tableau.");
        } catch (NullPointerException e) {
            System.out.println("Erreur : Le tableau est nul.");
        }
    }
}
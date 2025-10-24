package tn.tuniprod.gestionmagasin;

public class Main {
    public static void main(String[] args) {

        Produit p1 = new Produit(1021, "Lait", "Delice", 0.700);
        Produit p2 = new Produit(2510, "Yaourt", "Vitalait", 1.100);
        Produit p3 = new Produit(3250, "Tomate", "Sicam", 1.200);
        Produit p4 = new Produit(1021, "Lait", "Delice", 0.700);

        Magasin m1 = new Magasin(1, "Tunis", 5);
        Magasin m2 = new Magasin(2, "Sousse", 5);

        m1.ajouterProduit(p1);
        m1.ajouterProduit(p2);
        m2.ajouterProduit(p3);

        System.out.println("\n=== EXERCICE 3 ===");

        System.out.println("Comparer p1 et p2 : " + Produit.comparer(p1, p2));
        System.out.println("Comparer p1 et p4 : " + Produit.comparer(p1, p4));

        System.out.println("\nTest ajout doublon :");
        m1.ajouterProduit(p4);

        System.out.println("\nSuppression du produit Yaourt :");
        m1.supprimerProduit(p2);
        m1.afficherProduits();

        System.out.println("\nComparer magasin1 et magasin2 :");
        Magasin.comparerMagasin(m1, m2);
    }
}

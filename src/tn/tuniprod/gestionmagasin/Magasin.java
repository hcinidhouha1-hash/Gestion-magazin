package tn.tuniprod.gestionmagasin;

import java.util.ArrayList;

public class Magasin {
    private int id;
    private String adresse;
    private int capacite;
    private ArrayList<tn.tuniprod.gestionmagasin.Produit> produits;

    public Magasin(int id, String adresse, int capacite) {
        this.id = id;
        this.adresse = adresse;
        this.capacite = capacite;
        this.produits = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getAdresse() {
        return adresse;
    }

    public int getCapacite() {
        return capacite;
    }

    public int getNbProduits() {
        return produits.size();
    }

    public void afficherProduits() {
        System.out.println("Produits du magasin id=" + id + " :");
        for (tn.tuniprod.gestionmagasin.Produit p : produits) {
            System.out.println(p);
        }
    }

    public int chercherProduit(tn.tuniprod.gestionmagasin.Produit p) {
        for (int i = 0; i < produits.size(); i++) {
            if (produits.get(i).comparer(p)) {
                return i;
            }
        }
        return -1;
    }

    public boolean ajouterProduit(tn.tuniprod.gestionmagasin.Produit p) {
        if (produits.size() >= capacite) {
            System.out.println("Capacité maximale atteinte !");
            return false;
        }
        if (chercherProduit(p) != -1) {
            System.out.println("Produit déjà existant dans le magasin !");
            return false;
        }
        produits.add(p);
        System.out.println("Produit ajouté avec succès : " + p.getLibelle());
        return true;
    }

    public boolean supprimerProduit(tn.tuniprod.gestionmagasin.Produit p) {
        int pos = chercherProduit(p);
        if (pos != -1) {
            produits.remove(pos);
            System.out.println("Produit supprimé : " + p.getLibelle());
            return true;
        } else {
            System.out.println("Produit introuvable !");
            return false;
        }
    }

    public static void comparerMagasin(Magasin m1, Magasin m2) {
        if (m1.getNbProduits() > m2.getNbProduits()) {
            System.out.println("Le magasin " + m1.getId() + " a plus de produits (" + m1.getNbProduits() + ")");
        } else if (m2.getNbProduits() > m1.getNbProduits()) {
            System.out.println("Le magasin " + m2.getId() + " a plus de produits (" + m2.getNbProduits() + ")");
        } else {
            System.out.println("Les deux magasins ont le même nombre de produits (" + m1.getNbProduits() + ")");
        }
    }
}

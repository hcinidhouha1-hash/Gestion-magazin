package tn.tuniprod.gestionmagasin;

public class Produit {
    private int identifiant;
    private String libelle;
    private String marque;
    private double prix;

    public Produit() {}

    public Produit(int identifiant, String libelle, String marque) {
        this.identifiant = identifiant;
        this.libelle = libelle;
        this.marque = marque;
    }

    public Produit(int identifiant, String libelle, String marque, double prix) {
        this.identifiant = identifiant;
        this.libelle = libelle;
        this.marque = marque;
        setPrix(prix);
    }

    public int getIdentifiant() {
        return identifiant;
    }

    public String getLibelle() {
        return libelle;
    }

    public String getMarque() {
        return marque;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        if (prix >= 0)
            this.prix = prix;
        else
            System.out.println("Le prix ne peut pas être négatif !");
    }

    public void afficher() {
        System.out.println("Produit [id=" + identifiant + ", libellé=" + libelle + ", marque=" + marque + ", prix=" + prix + "]");
    }

    public boolean comparer(Produit p) {
        return this.identifiant == p.identifiant &&
                this.libelle.equals(p.libelle) &&
                this.prix == p.prix;
    }

    public static boolean comparer(Produit p1, Produit p2) {
        return p1.identifiant == p2.identifiant &&
                p1.libelle.equals(p2.libelle) &&
                p1.prix == p2.prix;
    }

    @Override
    public String toString() {
        return "Produit{" +
                "id=" + identifiant +
                ", libelle='" + libelle + '\'' +
                ", marque='" + marque + '\'' +
                ", prix=" + prix +
                '}';
    }
}
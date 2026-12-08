package tpjava;

public class Equipement {

    private int id;
    private String marque;
    private String modele;
    private double prixLocation;
    private boolean disponible;

    public Equipement(int id, String marque,String modele, double prixLocation) {
                      
        this.id = id;
        this.marque = marque;
        this.modele = modele;
        setPrixLocation(prixLocation);
        this.disponible = true;
    }

    public int getId() {
        return id;
    }

    public String getMarque() {
        return marque;
    }

    public String getModele() {
        return modele;
    }

    public double getPrixLocation() {
        return prixLocation;
    }

    public boolean estDisponible() {
        return disponible;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public void setPrixLocation(double prix) {
        if (prix > 0) {
            this.prixLocation = prix;
        }
    }

    public void louer() {
        if (disponible) {
            disponible = false;
            System.out.println("Equipement loue");
        } else {
            System.out.println("Equipement indisponible");
        }
    }

    public void retourner() {
        disponible = true;
        System.out.println("Retour effectue");
    }

    public void afficherInformations() {
        System.out.println("ID : " + id);
        System.out.println("Marque : " + marque);
        System.out.println("Modele : " + modele);
        System.out.println("Prix : " + prixLocation);
        System.out.println("Disponible : " + disponible);
    }
}
package tpjava;

public class Velo extends Equipement {

    private String typeVelo;

    public Velo(int id, String marque,String modele, double prix,String typeVelo) {
             
        super(id, marque, modele, prix);
        this.typeVelo = typeVelo;
    }

    @Override
    public void afficherInformations() {
        super.afficherInformations();
        System.out.println("Type de velo : " + typeVelo);
    }
}
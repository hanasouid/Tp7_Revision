package tpjava;

public class Trottinette extends Equipement {

    private boolean electrique;
    private double autonomie;

    public Trottinette(int id, String marque,String modele, double prix, boolean electrique, double autonomie) {
        
        super(id, marque, modele, prix);

        this.electrique = electrique;
        this.autonomie = autonomie;
    }

    @Override
    public void afficherInformations() {
        super.afficherInformations();
        System.out.println("Electrique : " + electrique);
        System.out.println("Autonomie : " + autonomie );
    }
}

package tpjava;
public class PoidsLourd extends Equipement {

    protected double capaciteCharge;

    public PoidsLourd(int id, String marque, String modele,double prix, double capaciteCharge, double poids) {
                      
        super(id, marque, modele, prix);
        this.capaciteCharge = capaciteCharge;
    }

    public double getCapaciteCharge() {
        return capaciteCharge;
    }

    @Override
    public void afficherInformations() {
        super.afficherInformations();
        System.out.println("Capacite de charge : " + capaciteCharge );
                        
    }
}

package tpjava;

public class Camion extends PoidsLourd {
	private int nombreRoues;
    public Camion(int id, String nom, String marque, double prix, double capaciteCharge, double poids, int nombreRoues) {
		super(id, nom, marque, prix, capaciteCharge, poids);
		this.nombreRoues=nombreRoues;
	}
    
    @Override
    public void afficherInformations() {
        System.out.println("Camion");
        super.afficherInformations();
        System.out.println("Nombre de roues : " + nombreRoues);
    }
}

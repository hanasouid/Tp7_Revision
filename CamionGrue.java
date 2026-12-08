package tpjava;

public class CamionGrue extends PoidsLourd {
	private double capaciteLevage;
    private double longueurFleche;
    public CamionGrue(int id, String nom, String marque, double prix, double capaciteCharge, double poids, double capaciteLevage,double longueurFleche) {
		super(id, nom, marque, prix, capaciteCharge, poids);
		this.capaciteLevage=capaciteLevage;
		this.longueurFleche= longueurFleche;
	}

    @Override
    public void afficherInformations() {
        System.out.println("CamionGrue");
        super.afficherInformations();
        System.out.println("Capacite de levage : "+ capaciteLevage );
        System.out.println("Longueur de fleche : "+ longueurFleche );
                         
    }
}

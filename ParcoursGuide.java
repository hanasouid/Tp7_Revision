package tpjava;

public class ParcoursGuide extends Parcours {
	private String nomGuide;
	public ParcoursGuide(String intitule, String villeDepart, int durre, String nomGuide) {
		super(intitule, villeDepart, durre);
		this.nomGuide=nomGuide;
		
		
	}
	public String getNomGuide() {
		return nomGuide;
	}
	@Override
	public String toString() {
		return super.toString()+"ParcoursGuide [nomGuide=" + nomGuide + "]";
	}
	

	

}

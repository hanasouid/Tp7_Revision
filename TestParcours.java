package tpjava;

public class TestParcours {
 public void main(String[] args) {
	 Parcours p1=new Parcours("visite touristique", "Sousse",4);
	 Parcours p2=new Parcours("visite culturelle", "Mahdia",3);
	 ParcoursGuide p3=new ParcoursGuide("visite touristique", "Monastir",3,"Amine");
	 System.out.println(p1);
	 System.out.println(p2);
	 System.out.println(p3);
	 p1.setDuree(5);
	 System.out.println(p1);
	 
	 String ville = "Mahdia";
	 String activite = "Visite guidée";
	 String texte = "Java et la POO";
	
     System.out.println("Longueur de ville : " + ville.length());

     System.out.println("Premier caractère : " + ville.charAt(0));

     System.out.println("Trois premiers caractères : " + ville.substring(0, 3));

     System.out.println("Concaténation : " + ville + " - " + activite);

     String autreVille = "Mahdia";
     System.out.println("egalite: " + ville.equals(autreVille));

     int nombre = 2026;
     String nombreTexte = String.valueOf(nombre);
     System.out.println("Conversion en String : " + nombreTexte);
     String chiffre = "123";
     int valeur = Integer.parseInt(chiffre);
     System.out.println("Conversion en int : " + valeur);
     System.out.println("Ville en majuscules : " + ville.toUpperCase());
     String copieVille = ville;
     System.out.println("Copie de ville : " + copieVille);
	 
	 
	 
 }
}

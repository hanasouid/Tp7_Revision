package tpjava;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        Agence agence = new Agence();

    
        PoidsLourd camion = new PoidsLourd(1,"Mercedes", "Actros", 250,  20, 12);
        	 
        Velo velo = new Velo(
            2, "Btwin", "Rockrider",
            15, "VTT"
        );

        Trottinette trottinette = new Trottinette( 3, "Xiaomi", "Pro 2", 20, true, 45);
        
        agence.ajouterEquipement(camion);
        agence.ajouterEquipement(velo);
        agence.ajouterEquipement(trottinette);

       
        System.out.println("Equipements disponibles");
        agence.afficherDisponibles();

        
        System.out.println("Recherche");
        Equipement e = agence.rechercherEquipement(1);

        if (e != null) {
            e.afficherInformations();
        }

        agence.modifierEquipement(  2, "Btwin", "Riverside", 18);
        
        Location location = new Location(
            1,
            "Ahmed",
            LocalDate.now(),
            LocalDate.now().plusDays(3),
            camion
        );

        agence.louerEquipement(location, camion);

        System.out.println("Apres location");
        agence.afficherDisponibles();

        System.out.println(" Liste des locations");
        agence.afficherLocations();

        agence.retournerEquipement(camion);

        agence.supprimerEquipement(3);
    }
}

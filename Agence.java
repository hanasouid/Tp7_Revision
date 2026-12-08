package tpjava;

import java.util.ArrayList;
import java.util.List;

public class Agence {

    private List<Equipement> parc = new ArrayList<>();
    private List<Location> locations = new ArrayList<>();
    
    public void ajouterEquipement(Equipement e) {
        if (rechercherEquipement(e.getId()) == null) {
            parc.add(e);
            System.out.println("Equipement ajoute ");
        } else {
            System.out.println("Existe deja");
        }
    }

    
    public void afficherDisponibles() {
        for (Equipement e : parc) {
            if (e.estDisponible()) {
                e.afficherInformations();
               
            }
        }
    }
    
    public Equipement rechercherEquipement(int id) {
        for (Equipement e : parc) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null;
    }

    
    public void modifierEquipement(int id, String marque,String modele, double prix) {

        Equipement e = rechercherEquipement(id);

        if (e != null) {
            e.setMarque(marque);
            e.setModele(modele);
            e.setPrixLocation(prix);
            System.out.println("Modification effectuee ");
        } else {
            System.out.println("Equipement introuvable ");
        }
    }


    public void supprimerEquipement(int id) {
        Equipement e = rechercherEquipement(id);

        if (e != null && e.estDisponible()) {
            parc.remove(e);
            System.out.println("Equipement supprime ");
        }
    }

   
    public void louerEquipement(Location location,
                                Equipement e) {

        if (parc.contains(e) && e.estDisponible()) {
            e.louer();
            locations.add(location);
        } else {
            System.out.println("Location impossible !");
        }
    }

    public void retournerEquipement(Equipement e) {

        if (parc.contains(e) && !e.estDisponible()) {
            e.retourner();
        } else {
            System.out.println("Retour impossible !");
        }
    }

    
    public void afficherLocations() {
        for (Location l : locations) {
            l.afficherLocation();
          
        }
    }
}

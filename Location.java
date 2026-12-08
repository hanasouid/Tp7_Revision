package tpjava;

import java.time.LocalDate;

public class Location {

    private int idLocation;
    private String nomClient;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private Equipement equipement;

    public Location(int idLocation, String nomClient,LocalDate dateDebut, LocalDate dateFin,  Equipement equipement) {
                  
        this.idLocation = idLocation;
        this.nomClient = nomClient;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.equipement = equipement;
    }

    public void afficherLocation() {
        System.out.println("Location : " + idLocation);
        System.out.println("Client : " + nomClient);
        System.out.println("Date debut : " + dateDebut);
        System.out.println("Date fin : " + dateFin);
        System.out.println("Equipement : " + equipement.getModele());
    }
}
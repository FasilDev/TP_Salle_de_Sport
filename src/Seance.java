import java.time.LocalDateTime;

public class Seance {
    private int id;
    private String nom;
    private LocalDateTime dateHeure;
    private int capaciteMax;

    public int getId() {
        return this.id;
    }

    public String getNom() {
        return this.nom;
    }

    public LocalDateTime getDateHeure() {
        return this.dateHeure;
    }

    public int getCapaciteMax() {
        return this.capaciteMax;
    }

    public String toString() {
        return "Id: " + this.id + " Nom: " + this.nom + " DateHeure: " + this.dateHeure + " CapaciteMax: " + this.capaciteMax;
    }
}
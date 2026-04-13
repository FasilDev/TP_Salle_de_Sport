import java.util.ArrayList;
import java.util.List;

public class Reservation {
    private Seance seance;
    private List<Prestation> prestations = new ArrayList<Prestation>();

    public enum StatutReservation {
        CONFIRMEE,
        ANNULEE
    }

    private StatutReservation statut = StatutReservation.CONFIRMEE;

   public void ajouterPrestation(Prestation p){
       prestations.add(p);
    }

    public double coutPrestations(){

        double coutPresta = 0;

        for (Prestation p : prestations) {
            coutPresta = coutPresta + p.getPrix();
        }

        return coutPresta;
    }

    public void annuler(){
       statut = StatutReservation.ANNULEE;
    }

    public Seance getSeance() {
       return seance;
    }

    public Reservation(Seance s) {
        this.seance = s;
    }

    public StatutReservation getStatut() {
       return statut;
    }

    public String toString() {
        return "Reservation : " + "\nSeance = " + seance + "\nStatut = " + statut + "\nPrestations = " + prestations +
                "\nTotal = " + coutPrestations();
    }
}


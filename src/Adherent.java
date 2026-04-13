import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Adherent {

    private int id;
    private String nom;
    private Abonnement abonnement;
    private List<Reservation> reservations = new ArrayList<>();

    public Reservation reserver(Seance s) {
        Reservation r = new Reservation(s);
        reservations.add(r);
        return r;
    }

    public double depensesTotales(){
        double total = 0;

        for (Reservation r : reservations) {
            if (r.getStatut() == Reservation.StatutReservation.CONFIRMEE)
            {
                total = total + r.coutPrestations() ;
            }
        }

        return total;
    }

    public List<Reservation> reservationsFutures() {

        List<Reservation> reservfutures = new ArrayList<>();

        for (Reservation r : reservations) {
            if (r.getSeance().getDateHeure().isAfter(LocalDateTime.now())) {
                reservfutures.add(r);
            }
        }

        return reservfutures;
    }

    public String toString() {
        return "Id: " + this.id + " Nom: " + this.nom + " Abonnement " + this.abonnement;
    }
}


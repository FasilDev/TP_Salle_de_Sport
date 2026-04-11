import java.time.LocalDate;

public abstract class Abonnement {
    private String reference;
    private LocalDate dateDebut;
    private int dureeMois;
    private double prixMensuel;

    public LocalDate dateFin() {
        return dateDebut.plusMonths(dureeMois);
    }

    public double CoutTotal() {
        return prixMensuel*dureeMois;
    }

    public abstract boolean permetAccesSauna();

    public abstract int seanceCoachInclus();

    public String toString() {
        return "Reference : " + reference + ", Date de début : " + dateDebut + ", durée : " + dureeMois + ", Prix Mensuel : " + prixMensuel;
    }
}

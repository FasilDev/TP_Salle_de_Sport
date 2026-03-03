public class Prestation {
    private String code;
    private String libelle;
    private double prix;

    public String getCode() {
        return this.code;
    }

    public String getLibelle() {
        return this.libelle;
    }

    public double getPrix() {
        return this.prix;
    }

    public String toString() {
        return "Code: " + this.code + " Libelle: " + this.libelle + " Prix: " + this.prix;
    }
}

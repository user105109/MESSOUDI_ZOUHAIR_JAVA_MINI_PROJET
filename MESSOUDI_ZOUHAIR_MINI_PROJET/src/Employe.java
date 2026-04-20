import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public abstract class Employe implements IPaye {
    protected int id;
    protected String nom;
    protected String email;
    protected String departement;
    protected LocalDate dateEmbauche;

    public Employe(int id, String nom, String email, String departement, LocalDate dateEmbauche) {
        this.id = id;
        this.nom = nom;
        this.email = email;
        this.departement = departement;
        this.dateEmbauche = dateEmbauche;
    }

    public int getAnciennete() {
        return (int) ChronoUnit.YEARS.between(dateEmbauche, LocalDate.now());
    }

    @Override
    public double calculerPrimeAnciennete() {
        int a = getAnciennete();
        if (a < 2) return 0;
        else if (a <= 5) return calculerSalaireBrut() * 0.05;
        else return calculerSalaireBrut() * 0.10;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getDepartement() { return departement; }
    public String getEmail() { return email; }
    public LocalDate getDateEmbauche() { return dateEmbauche; }
    public abstract String getType();
}
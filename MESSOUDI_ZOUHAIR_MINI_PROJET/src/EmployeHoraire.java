import java.time.LocalDate;

public class EmployeHoraire extends Employe {
    private double tauxHoraire;
    private double heuresTravaillees;

    public EmployeHoraire(int id, String nom, String email, String departement, LocalDate dateEmbauche,
                          double tauxHoraire, double heuresTravaillees) throws InvalidWorkDataException {
        super(id, nom, email, departement, dateEmbauche);
        if (heuresTravaillees > 240) throw new InvalidWorkDataException("Heures dépassent le plafond légal (240h)");
        this.tauxHoraire = tauxHoraire;
        this.heuresTravaillees = heuresTravaillees;
    }

    @Override
    public double calculerSalaireBrut() {
        double normal = Math.min(heuresTravaillees, 180) * tauxHoraire;
        double sup = Math.max(0, heuresTravaillees - 180) * tauxHoraire * 1.25;
        return normal + sup;
    }

    @Override
    public String getType() { return "HORAIRE"; }

    public double getTauxHoraire() { return tauxHoraire; }
    public double getHeuresTravaillees() { return heuresTravaillees; }
}
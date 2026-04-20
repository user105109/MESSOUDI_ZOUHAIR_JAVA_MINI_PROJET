import java.time.LocalDate;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        try {
            EmployeFixe ef = new EmployeFixe(1, "Karim", "karim@rh.ma", "IT",
                    LocalDate.of(2018, 3, 10), 8000, 1500);

            EmployeHoraire eh = new EmployeHoraire(2, "Sara", "sara@rh.ma", "RH",
                    LocalDate.of(2023, 6, 1), 50, 200);

            System.out.println("=== " + ef.getNom() + " ===");
            System.out.println("Brut: " + ef.calculerSalaireBrut());
            System.out.println("Prime ancienneté: " + ef.calculerPrimeAnciennete());
            System.out.println("Net: " + ef.calculerNetAPayer());

            System.out.println("=== " + eh.getNom() + " ===");
            System.out.println("Brut: " + eh.calculerSalaireBrut());
            System.out.println("Prime ancienneté: " + eh.calculerPrimeAnciennete());
            System.out.println("Net: " + eh.calculerNetAPayer());

            EmployeDAO dao = new EmployeDAO();
            dao.save(ef);
            dao.save(eh);

            Map<String, Double> masse = dao.getMasseSalarialeParDept();
            System.out.println("\n=== Masse Salariale par Département ===");
            masse.forEach((dept, total) -> System.out.println(dept + ": " + total + " DH"));

            dao.augmenterSalaireBase(10);

        } catch (InvalidWorkDataException e) {
            System.out.println("Erreur de données: " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
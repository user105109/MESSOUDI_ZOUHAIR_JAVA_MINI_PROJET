import java.sql.*;
import java.time.LocalDate;
import java.util.*;

public class EmployeDAO {

    public void save(Employe e) throws SQLException {
        String sql = "INSERT INTO employes (id, nom, email, departement, date_embauche, type, salaire_base, prime_performance, taux_horaire, heures_travaillees) VALUES (?,?,?,?,?,?,?,?,?,?)";
        PreparedStatement ps = DatabaseConnection.getInstance().prepareStatement(sql);
        ps.setInt(1, e.getId());
        ps.setString(2, e.getNom());
        ps.setString(3, e.getEmail());
        ps.setString(4, e.getDepartement());
        ps.setDate(5, Date.valueOf(e.getDateEmbauche()));
        ps.setString(6, e.getType());

        if (e instanceof EmployeFixe ef) {
            ps.setDouble(7, ef.getSalaireBase());
            ps.setDouble(8, ef.getPrimePerformance());
            ps.setNull(9, Types.DOUBLE);
            ps.setNull(10, Types.DOUBLE);
        } else {
            EmployeHoraire eh = (EmployeHoraire) e;
            ps.setNull(7, Types.DOUBLE);
            ps.setNull(8, Types.DOUBLE);
            ps.setDouble(9, eh.getTauxHoraire());
            ps.setDouble(10, eh.getHeuresTravaillees());
        }
        ps.executeUpdate();
    }

    public List<Employe> findAll() throws SQLException, InvalidWorkDataException {
        List<Employe> list = new ArrayList<>();
        ResultSet rs = DatabaseConnection.getInstance().createStatement()
                .executeQuery("SELECT * FROM employes");
        while (rs.next()) {
            String type = rs.getString("type");
            LocalDate date = rs.getDate("date_embauche").toLocalDate();
            if (type.equals("FIXE")) {
                list.add(new EmployeFixe(rs.getInt("id"), rs.getString("nom"), rs.getString("email"),
                        rs.getString("departement"), date,
                        rs.getDouble("salaire_base"), rs.getDouble("prime_performance")));
            } else {
                list.add(new EmployeHoraire(rs.getInt("id"), rs.getString("nom"), rs.getString("email"),
                        rs.getString("departement"), date,
                        rs.getDouble("taux_horaire"), rs.getDouble("heures_travaillees")));
            }
        }
        return list;
    }

    public Map<String, Double> getMasseSalarialeParDept() throws SQLException, InvalidWorkDataException {
        Map<String, Double> map = new LinkedHashMap<>();
        List<Employe> all = findAll();
        for (Employe e : all) {
            map.merge(e.getDepartement(), e.calculerNetAPayer(), Double::sum);
        }
        return map;
    }

    public void augmenterSalaireBase(double pourcentage) throws SQLException {
        String sql = "UPDATE employes SET salaire_base = salaire_base * ? WHERE type = 'FIXE'";
        PreparedStatement ps = DatabaseConnection.getInstance().prepareStatement(sql);
        ps.setDouble(1, 1 + pourcentage / 100);
        ps.executeUpdate();
    }
}
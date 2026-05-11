package rentalsystem.data;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Locale;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import rentalsystem.model.Inspection;
/**
 * Data access object for inspection records.
 */
public class InspectionDAO {

    public ObservableList<Inspection> getAll() {
        ObservableList<Inspection> list = FXCollections.observableArrayList();
        String query = "SELECT inspection_id, Contract_id, equipment_id, inspection_date, inspection_type, checklist_status, maintenance_performed "
                + "FROM dbo.Inspections ORDER BY inspection_id";

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(query);
                ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                Inspection inspection = new Inspection(
                        resultSet.getInt("inspection_id"),
                        resultSet.getInt("Contract_id"),
                        resultSet.getInt("equipment_id"),
                        resultSet.getDate("inspection_date").toLocalDate(),
                        resultSet.getString("inspection_type").trim(),
                        resultSet.getString("checklist_status").trim(),
                        resultSet.getString("maintenance_performed") == null ? ""
                                : resultSet.getString("maintenance_performed").trim());
                list.add(inspection);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public ObservableList<Inspection> search(String keyword) {
        ObservableList<Inspection> list = FXCollections.observableArrayList();
        String query = "SELECT inspection_id, Contract_id, equipment_id, inspection_date, inspection_type, checklist_status, maintenance_performed " + "FROM dbo.Inspections WHERE CAST(inspection_id AS VARCHAR(50)) LIKE ? " + "OR RTRIM(inspection_type) LIKE ? " + "OR RTRIM(checklist_status) LIKE ? " + "ORDER BY inspection_id";

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(query)) {
            String pattern = "%" + keyword.trim().toLowerCase(Locale.ROOT) + "%";
            statement.setString(1, pattern);
            statement.setString(2, pattern);
            statement.setString(3, pattern);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    Inspection inspection = new Inspection(
                            resultSet.getInt("inspection_id"),
                            resultSet.getInt("Contract_id"),
                            resultSet.getInt("equipment_id"),
                            resultSet.getDate("inspection_date").toLocalDate(),
                            resultSet.getString("inspection_type").trim(),
                            resultSet.getString("checklist_status").trim(),
                            resultSet.getString("maintenance_performed") == null ? ""
                                    : resultSet.getString("maintenance_performed").trim());
                    list.add(inspection);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean insert(Inspection inspection) {
        String query = "INSERT INTO dbo.Inspections (inspection_id, Contract_id, equipment_id, inspection_date, inspection_type, checklist_status, maintenance_performed) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, inspection.getInspectionId());
            statement.setInt(2, inspection.getContractId());
            statement.setInt(3, inspection.getEquipmentId());
            statement.setDate(4, Date.valueOf(inspection.getInspectionDate()));
            statement.setString(5, inspection.getInspectionType());
            statement.setString(6, inspection.getChecklistStatus());
            statement.setString(7, inspection.getMaintenancePerformed());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(Inspection inspection) {
        String query = "UPDATE dbo.Inspections SET Contract_id = ?, equipment_id = ?, inspection_date = ?, inspection_type = ?, checklist_status = ?, maintenance_performed = ? WHERE inspection_id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, inspection.getContractId());
            statement.setInt(2, inspection.getEquipmentId());
            statement.setDate(3, Date.valueOf(inspection.getInspectionDate()));
            statement.setString(4, inspection.getInspectionType());
            statement.setString(5, inspection.getChecklistStatus());
            statement.setString(6, inspection.getMaintenancePerformed());
            statement.setInt(7, inspection.getInspectionId());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(int inspectionId) {
        String query = "DELETE FROM dbo.Inspections WHERE inspection_id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, inspectionId);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
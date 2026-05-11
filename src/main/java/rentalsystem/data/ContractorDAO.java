package rentalsystem.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Locale;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import rentalsystem.model.Contractor;
/**
 * Data access object for contractor records.
 */
public class ContractorDAO {
    public ObservableList<Contractor> getAll() {
        ObservableList<Contractor> list = FXCollections.observableArrayList();
        String query = "SELECT contractor_id, company_name, credit_limit FROM dbo.Contractors ORDER BY contractor_id";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(query);
                ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                Contractor contractor = new Contractor(
                        resultSet.getInt("contractor_id"),
                        resultSet.getString("company_name").trim(),
                        resultSet.getBigDecimal("credit_limit"));
                list.add(contractor);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    public ObservableList<Contractor> search(String keyword) {
        ObservableList<Contractor> list = FXCollections.observableArrayList();
        String query = "SELECT contractor_id, company_name, credit_limit FROM dbo.Contractors " + "WHERE CAST(contractor_id AS VARCHAR(50)) LIKE ? " + "OR RTRIM(company_name) LIKE ? " + "ORDER BY contractor_id";

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(query)) {
            String pattern = "%" + keyword.trim().toLowerCase(Locale.ROOT) + "%";
            statement.setString(1, pattern);
            statement.setString(2, pattern);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    Contractor contractor = new Contractor(
                            resultSet.getInt("contractor_id"),
                            resultSet.getString("company_name").trim(),
                            resultSet.getBigDecimal("credit_limit"));
                    list.add(contractor);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean insert(Contractor contractor) {
        String query = "INSERT INTO dbo.Contractors (contractor_id, company_name, credit_limit) VALUES (?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, contractor.getContractorId());
            statement.setString(2, contractor.getCompanyName());
            statement.setBigDecimal(3, contractor.getCreditLimit());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(Contractor contractor) {
        String query = "UPDATE dbo.Contractors SET company_name = ?, credit_limit = ? WHERE contractor_id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, contractor.getCompanyName());
            statement.setBigDecimal(2, contractor.getCreditLimit());
            statement.setInt(3, contractor.getContractorId());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean delete(int contractorId) {
        String query = "DELETE FROM dbo.Contractors WHERE contractor_id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, contractorId);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
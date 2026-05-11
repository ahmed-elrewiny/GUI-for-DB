package rentalsystem.data;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Locale;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import rentalsystem.model.Contract;

/**
 * Data access object for contract records.
 */
public class ContractDAO {
    public ObservableList<Contract> getAll() {
        ObservableList<Contract> list = FXCollections.observableArrayList();
        String query = "SELECT Contract_id, contractor_id, start_date, end_date FROM dbo.Contract ORDER BY Contract_id";

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(query);
                ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                Contract contract = new Contract(
                        resultSet.getInt("Contract_id"),
                        resultSet.getInt("contractor_id"),
                        resultSet.getDate("start_date").toLocalDate(),
                        resultSet.getDate("end_date").toLocalDate());
                list.add(contract);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public ObservableList<Contract> search(String keyword) {
        ObservableList<Contract> list = FXCollections.observableArrayList();
        String query = "SELECT Contract_id, contractor_id, start_date, end_date FROM dbo.Contract "
                + "WHERE CAST(Contract_id AS VARCHAR(50)) LIKE ? "
                + "OR CAST(contractor_id AS VARCHAR(50)) LIKE ? "
                + "ORDER BY Contract_id";

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(query)) {
            String pattern = "%" + keyword.trim().toLowerCase(Locale.ROOT) + "%";
            statement.setString(1, pattern);
            statement.setString(2, pattern);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    Contract contract = new Contract(
                            resultSet.getInt("Contract_id"),
                            resultSet.getInt("contractor_id"),
                            resultSet.getDate("start_date").toLocalDate(),
                            resultSet.getDate("end_date").toLocalDate());
                    list.add(contract);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    public boolean insert(Contract contract) {
        String query = "INSERT INTO dbo.Contract (Contract_id, contractor_id, start_date, end_date) VALUES (?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, contract.getContractId());
            statement.setInt(2, contract.getContractorId());
            statement.setDate(3, Date.valueOf(contract.getStartDate()));
            statement.setDate(4, Date.valueOf(contract.getEndDate()));
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean update(Contract contract) {
        String query = "UPDATE dbo.Contract SET contractor_id = ?, start_date = ?, end_date = ? WHERE Contract_id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, contract.getContractorId());
            statement.setDate(2, Date.valueOf(contract.getStartDate()));
            statement.setDate(3, Date.valueOf(contract.getEndDate()));
            statement.setInt(4, contract.getContractId());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(int contractId) {
        String query = "DELETE FROM dbo.Contract WHERE Contract_id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, contractId);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
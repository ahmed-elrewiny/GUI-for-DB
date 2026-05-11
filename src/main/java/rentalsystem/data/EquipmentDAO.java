package rentalsystem.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Locale;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import rentalsystem.model.Equipment;

/**
 * Data access object for equipment records.
 */
public class EquipmentDAO {

    public ObservableList<Equipment> getAll() throws SQLException {
        ObservableList<Equipment> list = FXCollections.observableArrayList();
        String query = "SELECT equipment_id, Yard_ID, Model, Engine_Power, Price_Per_Hour, status FROM dbo.Equipment ORDER BY equipment_id";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(query);
                ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                Equipment equipment = new Equipment(
                        resultSet.getInt("equipment_id"),
                        resultSet.getInt("Yard_ID"),
                        resultSet.getString("Model").trim(),
                        resultSet.getInt("Engine_Power"),
                        resultSet.getDouble("Price_Per_Hour"),
                        resultSet.getString("status").trim());
                list.add(equipment);
            }
        }
        return list;
    }
    public ObservableList<Equipment> search(String keyword) throws SQLException {
        ObservableList<Equipment> list = FXCollections.observableArrayList();
        String query = "SELECT equipment_id, Yard_ID, Model, Engine_Power, Price_Per_Hour, status FROM dbo.Equipment " + "WHERE CAST(equipment_id AS VARCHAR(50)) LIKE ? " + "OR RTRIM(Model) LIKE ? " + "OR RTRIM(status) LIKE ? " + "ORDER BY equipment_id";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(query)) {
            String pattern = "%" + keyword.trim().toLowerCase(Locale.ROOT) + "%";
            statement.setString(1, pattern);
            statement.setString(2, pattern);
            statement.setString(3, pattern);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    Equipment equipment = new Equipment(
                            resultSet.getInt("equipment_id"),
                            resultSet.getInt("Yard_ID"),
                            resultSet.getString("Model").trim(),
                            resultSet.getInt("Engine_Power"),
                            resultSet.getDouble("Price_Per_Hour"),
                            resultSet.getString("status").trim());
                    list.add(equipment);
                }
            }
        }
        return list;
    }

    public boolean insert(Equipment equipment) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection()) {
            ensureYardExists(connection, equipment.getYardId());

            String query = "INSERT INTO dbo.Equipment (equipment_id, Yard_ID, Model, Engine_Power, Price_Per_Hour, status) VALUES (?, ?, ?, ?, ?, ?)";
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setInt(1, equipment.getEquipmentId());
                statement.setInt(2, equipment.getYardId());
                statement.setString(3, equipment.getModel());
                statement.setInt(4, equipment.getEnginePower());
                statement.setDouble(5, equipment.getPricePerHour());
                statement.setString(6, equipment.getStatus());
                return statement.executeUpdate() > 0;
            }
        }
    }

    private void ensureYardExists(Connection connection, int yardId) throws SQLException {
        if (!yardExists(connection, yardId)) {
            insertYard(connection, yardId);
        }
    }

    private boolean yardExists(Connection connection, int yardId) throws SQLException {
        String query = "SELECT 1 FROM dbo.Yards WHERE Yard_ID = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, yardId);
            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next();
            }
        }
    }

    private boolean insertYard(Connection connection, int yardId) throws SQLException {
        String query = "INSERT INTO dbo.Yards (Yard_ID, Capacity) VALUES (?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, yardId);
            statement.setInt(2, 1);
            return statement.executeUpdate() > 0;
        }
    }

    public boolean update(Equipment equipment) throws SQLException {
        String query = "UPDATE dbo.Equipment SET Yard_ID = ?, Model = ?, Engine_Power = ?, Price_Per_Hour = ?, status = ? WHERE equipment_id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, equipment.getYardId());
            statement.setString(2, equipment.getModel());
            statement.setInt(3, equipment.getEnginePower());
            statement.setDouble(4, equipment.getPricePerHour());
            statement.setString(5, equipment.getStatus());
            statement.setInt(6, equipment.getEquipmentId());
            return statement.executeUpdate() > 0;
        }
    }

    public boolean delete(int equipmentId) throws SQLException {
        String query = "DELETE FROM dbo.Equipment WHERE equipment_id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, equipmentId);
            return statement.executeUpdate() > 0;
        }
    }
}
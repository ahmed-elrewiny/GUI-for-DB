package rentalsystem.controller;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import rentalsystem.data.EquipmentDAO;
import rentalsystem.model.Equipment;

public class EquipmentController implements Initializable {

    @FXML
    private TextField equipmentIdField;
    @FXML
    private TextField yardIdField;
    @FXML
    private TextField modelField;
    @FXML
    private TextField enginePowerField;
    @FXML
    private TextField pricePerHourField;
    @FXML
    private TextField statusField;
    @FXML
    private TextField searchField;
    @FXML
    private TableView<Equipment> equipmentTable;
    @FXML
    private TableColumn<Equipment, Integer> equipmentIdColumn;
    @FXML
    private TableColumn<Equipment, Integer> yardIdColumn;
    @FXML
    private TableColumn<Equipment, String> modelColumn;
    @FXML
    private TableColumn<Equipment, Integer> enginePowerColumn;
    @FXML
    private TableColumn<Equipment, Double> pricePerHourColumn;
    @FXML
    private TableColumn<Equipment, String> statusColumn;

    private final EquipmentDAO equipmentDAO = new EquipmentDAO();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        equipmentIdColumn.setCellValueFactory(new PropertyValueFactory<>("equipmentId"));
        yardIdColumn.setCellValueFactory(new PropertyValueFactory<>("yardId"));
        modelColumn.setCellValueFactory(new PropertyValueFactory<>("model"));
        enginePowerColumn.setCellValueFactory(new PropertyValueFactory<>("enginePower"));
        pricePerHourColumn.setCellValueFactory(new PropertyValueFactory<>("pricePerHour"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

        equipmentTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, selected) -> {
            if (selected != null) {
                populateForm(selected);
            }
        });

        try {
            loadEquipment();
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Database Error", "Failed to load equipment: " + e.getMessage());
        }
    }

    @FXML
    private void handleAddEquipment() {
        if (!validateInput()) {
            return;
        }

        Equipment equipment = new Equipment(
                Integer.parseInt(equipmentIdField.getText().trim()),
                Integer.parseInt(yardIdField.getText().trim()),
                modelField.getText().trim(),
                Integer.parseInt(enginePowerField.getText().trim()),
                Double.parseDouble(pricePerHourField.getText().trim()),
                statusField.getText().trim());

        try {
            if (equipmentDAO.insert(equipment)) {
                showAlert(Alert.AlertType.INFORMATION, "Added", "Equipment record added successfully.");
                loadEquipment();
                clearForm();
            } else {
                showAlert(Alert.AlertType.ERROR, "Add failed", "Unable to add equipment.");
            }
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Database Error", "Failed to add equipment: " + e.getMessage());
        }
    }

    @FXML
    private void handleUpdateEquipment() {
        if (!validateInput()) {
            return;
        }

        Equipment equipment = new Equipment(
                Integer.parseInt(equipmentIdField.getText().trim()),
                Integer.parseInt(yardIdField.getText().trim()),
                modelField.getText().trim(),
                Integer.parseInt(enginePowerField.getText().trim()),
                Double.parseDouble(pricePerHourField.getText().trim()),
                statusField.getText().trim());

        try {
            if (equipmentDAO.update(equipment)) {
                showAlert(Alert.AlertType.INFORMATION, "Updated", "Equipment record updated successfully.");
                loadEquipment();
                clearForm();
            } else {
                showAlert(Alert.AlertType.ERROR, "Update failed", "Unable to update equipment.");
            }
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Database Error", "Failed to update equipment: " + e.getMessage());
        }
    }

    @FXML
    private void handleDeleteEquipment() {
        String idText = equipmentIdField.getText().trim();
        if (idText.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Missing ID", "Please enter Equipment ID.");
            return;
        }

        try {
            if (equipmentDAO.delete(Integer.parseInt(idText))) {
                showAlert(Alert.AlertType.INFORMATION, "Deleted", "Equipment record deleted successfully.");
                loadEquipment();
                clearForm();
            } else {
                showAlert(Alert.AlertType.ERROR, "Delete failed", "Unable to delete equipment.");
            }
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Database Error", "Failed to delete equipment: " + e.getMessage());
        }
    }

    @FXML
    private void handleSearchEquipment() {
        String query = searchField.getText().trim();
        if (query.isEmpty()) {
            try {
                loadEquipment();
            } catch (SQLException e) {
                showAlert(Alert.AlertType.ERROR, "Database Error", "Failed to load equipment: " + e.getMessage());
            }
            return;
        }
        try {
            ObservableList<Equipment> results = equipmentDAO.search(query);
            equipmentTable.setItems(results);
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Database Error", "Failed to search equipment: " + e.getMessage());
        }
    }

    @FXML
    private void handleRefreshEquipment() {
        try {
            loadEquipment();
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Database Error", "Failed to load equipment: " + e.getMessage());
        }
        clearForm();
    }

    private void loadEquipment() throws SQLException {
        equipmentTable.setItems(equipmentDAO.getAll());
    }

    private void populateForm(Equipment selected) {
        equipmentIdField.setText(String.valueOf(selected.getEquipmentId()));
        yardIdField.setText(String.valueOf(selected.getYardId()));
        modelField.setText(selected.getModel());
        enginePowerField.setText(String.valueOf(selected.getEnginePower()));
        pricePerHourField.setText(String.valueOf(selected.getPricePerHour()));
        statusField.setText(selected.getStatus());
    }

    private void clearForm() {
        equipmentIdField.clear();
        yardIdField.clear();
        modelField.clear();
        enginePowerField.clear();
        pricePerHourField.clear();
        statusField.clear();
        searchField.clear();
    }

    private boolean validateInput() {
        if (equipmentIdField.getText().trim().isEmpty() || yardIdField.getText().trim().isEmpty() || modelField.getText().trim().isEmpty() || enginePowerField.getText().trim().isEmpty() || pricePerHourField.getText().trim().isEmpty() || statusField.getText().trim().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Invalid input", "Please complete all equipment fields.");
            return false;
        }

        if (!equipmentIdField.getText().trim().matches("\\d+") || !yardIdField.getText().trim().matches("\\d+") || !enginePowerField.getText().trim().matches("\\d+")) {
            showAlert(Alert.AlertType.WARNING, "Invalid IDs", "Equipment ID, Yard ID and Engine Power must be numeric.");
            return false;
        }

        try {
            Double.parseDouble(pricePerHourField.getText().trim());
        } catch (NumberFormatException ex) {
            showAlert(Alert.AlertType.WARNING, "Invalid price", "Price per hour must be a valid number.");
            return false;
        }

        return true;
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
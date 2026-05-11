package rentalsystem.controller;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import rentalsystem.data.InspectionDAO;
import rentalsystem.model.Inspection;

public class InspectionController implements Initializable {

    @FXML
    private TextField inspectionIdField;
    @FXML
    private TextField contractIdField;
    @FXML
    private TextField equipmentIdField;
    @FXML
    private DatePicker inspectionDatePicker;
    @FXML
    private TextField inspectionTypeField;
    @FXML
    private TextField checklistStatusField;
    @FXML
    private TextArea maintenanceField;
    @FXML
    private TextField searchField;
    @FXML
    private TableView<Inspection> inspectionTable;
    @FXML
    private TableColumn<Inspection, Integer> inspectionIdColumn;
    @FXML
    private TableColumn<Inspection, Integer> contractIdColumn;
    @FXML
    private TableColumn<Inspection, Integer> equipmentIdColumn;
    @FXML
    private TableColumn<Inspection, LocalDate> inspectionDateColumn;
    @FXML
    private TableColumn<Inspection, String> inspectionTypeColumn;
    @FXML
    private TableColumn<Inspection, String> checklistStatusColumn;
    @FXML
    private TableColumn<Inspection, String> maintenanceColumn;

    private final InspectionDAO inspectionDAO = new InspectionDAO();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        inspectionIdColumn.setCellValueFactory(new PropertyValueFactory<>("inspectionId"));
        contractIdColumn.setCellValueFactory(new PropertyValueFactory<>("contractId"));
        equipmentIdColumn.setCellValueFactory(new PropertyValueFactory<>("equipmentId"));
        inspectionDateColumn.setCellValueFactory(new PropertyValueFactory<>("inspectionDate"));
        inspectionTypeColumn.setCellValueFactory(new PropertyValueFactory<>("inspectionType"));
        checklistStatusColumn.setCellValueFactory(new PropertyValueFactory<>("checklistStatus"));
        maintenanceColumn.setCellValueFactory(new PropertyValueFactory<>("maintenancePerformed"));

        inspectionTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, selected) -> {
            if (selected != null) {
                populateForm(selected);
            }
        });

        loadInspections();
    }

    @FXML
    private void handleAddInspection() {
        if (!validateInput()) {
            return;
        }

        Inspection inspection = new Inspection(
                Integer.parseInt(inspectionIdField.getText().trim()),
                Integer.parseInt(contractIdField.getText().trim()),
                Integer.parseInt(equipmentIdField.getText().trim()),
                inspectionDatePicker.getValue(),
                inspectionTypeField.getText().trim(),
                checklistStatusField.getText().trim(),
                maintenanceField.getText().trim());

        if (inspectionDAO.insert(inspection)) {
            showAlert(Alert.AlertType.INFORMATION, "Inspection added", "Inspection record has been added successfully.");
            loadInspections();
            clearForm();
        } else {
            showAlert(Alert.AlertType.ERROR, "Insert failed", "Unable to add inspection. Please check values and try again.");
        }
    }

    @FXML
    private void handleUpdateInspection() {
        if (!validateInput()) {
            return;
        }

        Inspection inspection = new Inspection(
                Integer.parseInt(inspectionIdField.getText().trim()),
                Integer.parseInt(contractIdField.getText().trim()),
                Integer.parseInt(equipmentIdField.getText().trim()),
                inspectionDatePicker.getValue(),
                inspectionTypeField.getText().trim(),
                checklistStatusField.getText().trim(),
                maintenanceField.getText().trim());

        if (inspectionDAO.update(inspection)) {
            showAlert(Alert.AlertType.INFORMATION, "Inspection updated", "Inspection record has been updated successfully.");
            loadInspections();
            clearForm();
        } else {
            showAlert(Alert.AlertType.ERROR, "Update failed", "Unable to update inspection. Verify the inspection ID exists.");
        }
    }

    @FXML
    private void handleDeleteInspection() {
        String idText = inspectionIdField.getText().trim();
        if (idText.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Missing ID", "Please enter the Inspection ID before deleting.");
            return;
        }

        if (inspectionDAO.delete(Integer.parseInt(idText))) {
            showAlert(Alert.AlertType.INFORMATION, "Inspection deleted", "Inspection record has been deleted successfully.");
            loadInspections();
            clearForm();
        } else {
            showAlert(Alert.AlertType.ERROR, "Delete failed", "Unable to delete inspection. Verify the Inspection ID exists.");
        }
    }

    @FXML
    private void handleSearchInspection() {
        String query = searchField.getText().trim();
        if (query.isEmpty()) {
            loadInspections();
            return;
        }

        ObservableList<Inspection> results = inspectionDAO.search(query);
        inspectionTable.setItems(results);
    }

    @FXML
    private void handleRefreshInspection() {
        loadInspections();
        clearForm();
    }

    private void loadInspections() {
        inspectionTable.setItems(inspectionDAO.getAll());
    }

    private void populateForm(Inspection inspection) {
        inspectionIdField.setText(String.valueOf(inspection.getInspectionId()));
        contractIdField.setText(String.valueOf(inspection.getContractId()));
        equipmentIdField.setText(String.valueOf(inspection.getEquipmentId()));
        inspectionDatePicker.setValue(inspection.getInspectionDate());
        inspectionTypeField.setText(inspection.getInspectionType());
        checklistStatusField.setText(inspection.getChecklistStatus());
        maintenanceField.setText(inspection.getMaintenancePerformed());
    }

    private void clearForm() {
        inspectionIdField.clear();
        contractIdField.clear();
        equipmentIdField.clear();
        inspectionDatePicker.setValue(null);
        inspectionTypeField.clear();
        checklistStatusField.clear();
        maintenanceField.clear();
        searchField.clear();
    }

    private boolean validateInput() {
        String inspectionIdText = inspectionIdField.getText().trim();
        String contractIdText = contractIdField.getText().trim();
        String equipmentIdText = equipmentIdField.getText().trim();
        LocalDate inspectionDate = inspectionDatePicker.getValue();
        String inspectionType = inspectionTypeField.getText().trim();
        String checklistStatus = checklistStatusField.getText().trim();

        if (inspectionIdText.isEmpty() || contractIdText.isEmpty() || equipmentIdText.isEmpty() || inspectionDate == null || inspectionType.isEmpty() || checklistStatus.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Invalid input", "Please complete all inspection fields.");
            return false;
        }

        if (!inspectionIdText.matches("\\d+") || !contractIdText.matches("\\d+") || !equipmentIdText.matches("\\d+")) {
            showAlert(Alert.AlertType.WARNING, "Invalid IDs", "Inspection ID, Contract ID and Equipment ID must be numeric.");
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
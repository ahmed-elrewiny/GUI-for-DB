package rentalsystem.controller;
import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;


import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import rentalsystem.data.ContractDAO;
import rentalsystem.model.Contract;

public class ContractController implements Initializable {
    @FXML
    private TextField contractIdField;
    @FXML
    private TextField contractorIdField;
    @FXML
    private DatePicker startDatePicker;
    @FXML
    private DatePicker endDatePicker;
    @FXML
    private TextField searchField;
    @FXML
    private TableView<Contract> contractTable;
    @FXML
    private TableColumn<Contract, Integer> contractIdColumn;
    @FXML
    private TableColumn<Contract, Integer> contractorIdColumn;
    @FXML
    private TableColumn<Contract, LocalDate> startDateColumn;
    @FXML
    private TableColumn<Contract, LocalDate> endDateColumn;
    private final ContractDAO contractDAO = new ContractDAO();
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        contractIdColumn.setCellValueFactory(new PropertyValueFactory<>("contractId"));
        contractorIdColumn.setCellValueFactory(new PropertyValueFactory<>("contractorId"));
        startDateColumn.setCellValueFactory(new PropertyValueFactory<>("startDate"));
        endDateColumn.setCellValueFactory(new PropertyValueFactory<>("endDate"));
        contractTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, selected) -> {
            if (selected != null) {
                populateForm(selected);
            }
        });

        loadContracts();
    }
    @FXML
    private void handleAddContract() {
        if (!validateInput()) {
            return;
        }

        Contract contract = new Contract(
                Integer.parseInt(contractIdField.getText().trim()),
                Integer.parseInt(contractorIdField.getText().trim()),
                startDatePicker.getValue(),
                endDatePicker.getValue());

        if (contractDAO.insert(contract)) {
            showAlert(Alert.AlertType.INFORMATION, "Contract added", "Contract has been added successfully.");
            loadContracts();
            clearForm();
        } else {
            showAlert(Alert.AlertType.ERROR, "Insert failed", "Unable to add contract. Please check values and try again.");
        }
    }
    @FXML
    private void handleUpdateContract() {
        if (!validateInput()) {
            return;
        }
        Contract contract = new Contract(
                Integer.parseInt(contractIdField.getText().trim()),
                Integer.parseInt(contractorIdField.getText().trim()),
                startDatePicker.getValue(),
                endDatePicker.getValue());

        if (contractDAO.update(contract)) {
            showAlert(Alert.AlertType.INFORMATION, "Contract updated", "Contract has been updated successfully.");
            loadContracts();
            clearForm();
        } else {
            showAlert(Alert.AlertType.ERROR, "Update failed", "Unable to update contract. Verify the contract ID exists.");
        }
    }
    @FXML
    private void handleDeleteContract() {
        String idText = contractIdField.getText().trim();
        if (idText.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Missing ID", "Please enter the Contract ID before deleting.");
            return;
        }

        if (contractDAO.delete(Integer.parseInt(idText))) {
            showAlert(Alert.AlertType.INFORMATION, "Contract deleted", "Contract has been deleted successfully.");
            loadContracts();
            clearForm();
        } else {
            showAlert(Alert.AlertType.ERROR, "Delete failed", "Unable to delete contract. Verify the Contract ID exists.");
        }
    }

    @FXML
    private void handleSearchContract() {
        String query = searchField.getText().trim();
        if (query.isEmpty()) {
            loadContracts();
            return;
        }
        ObservableList<Contract> results = contractDAO.search(query);
        contractTable.setItems(results);
    }

    @FXML
    private void handleRefreshContract() {
        loadContracts();
        clearForm();
    }
    private void loadContracts() {
        contractTable.setItems(contractDAO.getAll());
    }
    private void populateForm(Contract contract) {
        contractIdField.setText(String.valueOf(contract.getContractId()));
        contractorIdField.setText(String.valueOf(contract.getContractorId()));
        startDatePicker.setValue(contract.getStartDate());
        endDatePicker.setValue(contract.getEndDate());
    }
    private void clearForm() {
        contractIdField.clear();
        contractorIdField.clear();
        startDatePicker.setValue(null);
        endDatePicker.setValue(null);
        searchField.clear();
    }
    private boolean validateInput() {
        String contractIdText = contractIdField.getText().trim();
        String contractorIdText = contractorIdField.getText().trim();
        LocalDate startDate = startDatePicker.getValue();
        LocalDate endDate = endDatePicker.getValue();

        if (contractIdText.isEmpty() || contractorIdText.isEmpty() || startDate == null || endDate == null) {
            showAlert(Alert.AlertType.WARNING, "Invalid input", "Please provide all contract details.");
            return false;
        }

        if (!contractIdText.matches("\\d+") || !contractorIdText.matches("\\d+")) {
            showAlert(Alert.AlertType.WARNING, "Invalid IDs", "Contract ID and Contractor ID must be numeric.");
            return false;
        }

        if (endDate.isBefore(startDate)) {
            showAlert(Alert.AlertType.WARNING, "Invalid dates", "End date must be after or equal to start date.");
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
package rentalsystem.controller;
import java.math.BigDecimal;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import rentalsystem.data.ContractorDAO;
import rentalsystem.model.Contractor;

public class ContractorController implements Initializable {
    @FXML
    private TextField contractorIdField;
    @FXML
    private TextField companyNameField;
    @FXML
    private TextField creditLimitField;
    @FXML
    private TextField searchField;
    @FXML
    private TableView<Contractor> contractorTable;
    @FXML
    private TableColumn<Contractor, Integer> contractorIdColumn;
    @FXML
    private TableColumn<Contractor, String> companyNameColumn;
    @FXML
    private TableColumn<Contractor, BigDecimal> creditLimitColumn;
    private final ContractorDAO contractorDAO = new ContractorDAO();
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        contractorIdColumn.setCellValueFactory(new PropertyValueFactory<>("contractorId"));
        companyNameColumn.setCellValueFactory(new PropertyValueFactory<>("companyName"));
        creditLimitColumn.setCellValueFactory(new PropertyValueFactory<>("creditLimit"));

        contractorTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, selected) -> {
            if (selected != null) {
                populateForm(selected);
            }
        });

        loadContractors();
    }

    @FXML
    private void handleAddContractor() {
        if (!validateInput()) {
            return;
        }
        Contractor contractor = new Contractor(
                Integer.parseInt(contractorIdField.getText().trim()),
                companyNameField.getText().trim(),
                new BigDecimal(creditLimitField.getText().trim()));
        if (contractorDAO.insert(contractor)) {
            showAlert(Alert.AlertType.INFORMATION, "Added", "Contractor record added successfully.");
            loadContractors();
            clearForm();
        } else {
            showAlert(Alert.AlertType.ERROR, "Add failed", "Unable to add contractor.");
        }
    }
    @FXML
    private void handleUpdateContractor() {
        if (!validateInput()) {
            return;
        }
        Contractor contractor = new Contractor(
                Integer.parseInt(contractorIdField.getText().trim()),
                companyNameField.getText().trim(),
                new BigDecimal(creditLimitField.getText().trim()));

        if (contractorDAO.update(contractor)) {
            showAlert(Alert.AlertType.INFORMATION, "Updated", "Contractor record updated successfully.");
            loadContractors();
            clearForm();
        } else {
            showAlert(Alert.AlertType.ERROR, "Update failed", "Unable to update contractor.");
        }
    }
    @FXML
    private void handleDeleteContractor() {
        String idText = contractorIdField.getText().trim();
        if (idText.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Missing ID", "Please enter Contractor ID.");
            return;
        }
        if (contractorDAO.delete(Integer.parseInt(idText))) {
            showAlert(Alert.AlertType.INFORMATION, "Deleted", "Contractor record deleted successfully.");
            loadContractors();
            clearForm();
        } else {
            showAlert(Alert.AlertType.ERROR, "Delete failed", "Unable to delete contractor.");
        }
    }
    @FXML
    private void handleSearchContractor() {
        String query = searchField.getText().trim();
        if (query.isEmpty()) {
            loadContractors();
            return;
        }
        ObservableList<Contractor> results = contractorDAO.search(query);
        contractorTable.setItems(results);
    }

    @FXML
    private void handleRefreshContractor() {
        loadContractors();
        clearForm();
    }

    private void loadContractors() {
        contractorTable.setItems(contractorDAO.getAll());
    }
    private void populateForm(Contractor contractor) {
        contractorIdField.setText(String.valueOf(contractor.getContractorId()));
        companyNameField.setText(contractor.getCompanyName());
        creditLimitField.setText(contractor.getCreditLimit().toPlainString());
    }

    private void clearForm() {
        contractorIdField.clear();
        companyNameField.clear();
        creditLimitField.clear();
        searchField.clear();
    }
    private boolean validateInput() {
        if (contractorIdField.getText().trim().isEmpty()
                || companyNameField.getText().trim().isEmpty()
                || creditLimitField.getText().trim().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Invalid input", "Please complete all contractor fields.");
            return false;
        }
        if (!contractorIdField.getText().trim().matches("\\d+")) {
            showAlert(Alert.AlertType.WARNING, "Invalid ID", "Contractor ID must be numeric.");
            return false;
        }
        try {
            new BigDecimal(creditLimitField.getText().trim());
        } catch (NumberFormatException ex) {
            showAlert(Alert.AlertType.WARNING, "Invalid amount", "Credit limit must be a valid number.");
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
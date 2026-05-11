package rentalsystem.controller;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import rentalsystem.data.ContractDAO;
import rentalsystem.data.ContractorDAO;
import rentalsystem.data.EquipmentDAO;
import rentalsystem.data.InspectionDAO;

public class DashboardHomeController implements Initializable {

    @FXML
    private Label equipmentCountLabel;
    @FXML
    private Label contractorCountLabel;
    @FXML
    private Label contractCountLabel;
    @FXML
    private Label inspectionCountLabel;

    private final EquipmentDAO equipmentDAO = new EquipmentDAO();
    private final ContractorDAO contractorDAO = new ContractorDAO();
    private final ContractDAO contractDAO = new ContractDAO();
    private final InspectionDAO inspectionDAO = new InspectionDAO();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        loadSummaryCounts();
    }

    private void loadSummaryCounts() {
        equipmentCountLabel.setText(loadCount(() -> equipmentDAO.getAll().size()));
        contractorCountLabel.setText(loadCount(() -> contractorDAO.getAll().size()));
        contractCountLabel.setText(loadCount(() -> contractDAO.getAll().size()));
        inspectionCountLabel.setText(loadCount(() -> inspectionDAO.getAll().size()));
    }

    private String loadCount(CountSupplier supplier) {
        try {
            return String.valueOf(supplier.get());
        } catch (SQLException ex) {
            return "—";
        }
    }

    @FunctionalInterface
    private interface CountSupplier {
        int get() throws SQLException;
    }
}
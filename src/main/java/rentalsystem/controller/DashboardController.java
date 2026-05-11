package rentalsystem.controller;
import java.io.IOException;
import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.ResourceBundle;
import javafx.animation.Interpolator;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

public class DashboardController implements Initializable {
    private static final String LIGHT_THEME = "/rentalsystem/theme-light.css";
    private static final String DARK_THEME = "/rentalsystem/theme-dark.css";
    @FXML
    private AnchorPane contentPane;
    @FXML
    private VBox sidebar;
    @FXML
    private Button dashboardButton;
    @FXML
    private Button equipmentButton;
    @FXML
    private Button contractorButton;
    @FXML
    private Button contractButton;
    @FXML
    private Button inspectionButton;
    @FXML
    private Button themeToggleButton;
    @FXML
    private Button sidebarToggleButton;
    @FXML
    private Button sidebarCollapseButton;
    @FXML
    private Label sidebarTitle;
    @FXML
    private Label sidebarSubtitle;
    private final List<Button> navButtons = new java.util.ArrayList<>();
    private boolean darkMode = true;
    private boolean sidebarCollapsed = false;
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        navButtons.addAll(
                Arrays.asList(dashboardButton, equipmentButton, contractorButton, contractButton, inspectionButton));
        showDashboard();
        updateThemeButton();
    }
    @FXML
    private void showDashboard() {
        loadModule("dashboard_home.fxml");
        setActiveButton(dashboardButton);
    }
    @FXML
    private void showEquipment() {
        loadModule("equipment.fxml");
        setActiveButton(equipmentButton);
    }
    @FXML
    private void showContractors() {
        loadModule("contractor.fxml");
        setActiveButton(contractorButton);
    }
    @FXML
    private void showContracts() {
        loadModule("contract.fxml");
        setActiveButton(contractButton);
    }
    @FXML
    private void showInspections() {
        loadModule("inspection.fxml");
        setActiveButton(inspectionButton);
    }
    @FXML
    private void toggleTheme() {
        Scene scene = contentPane.getScene();
        if (scene == null) {
            return;
        }
        String currentTheme = darkMode ? DARK_THEME : LIGHT_THEME;
        String nextTheme = darkMode ? LIGHT_THEME : DARK_THEME;
        scene.getStylesheets().remove(getClass().getResource(currentTheme).toExternalForm());
        scene.getStylesheets().add(getClass().getResource(nextTheme).toExternalForm());
        darkMode = !darkMode;
        updateThemeButton();
    }
    @FXML
    private void toggleSidebar() {
        sidebarCollapsed = !sidebarCollapsed;
        double targetWidth = sidebarCollapsed ? 86 : 250;
        Timeline timeline = new Timeline(
                new KeyFrame(Duration.millis(260),
                        new KeyValue(sidebar.prefWidthProperty(), targetWidth, Interpolator.EASE_BOTH)));
        timeline.play();
        sidebarTitle.setVisible(!sidebarCollapsed);
        sidebarSubtitle.setVisible(!sidebarCollapsed);
        sidebarCollapseButton.setText(sidebarCollapsed ? "▶" : "Collapse");
        updateSidebarLabels();
    }
    private void updateSidebarLabels() {
        equipmentButton.setText(sidebarCollapsed ? "🛠" : "Equipment");
        contractorButton.setText(sidebarCollapsed ? "🏢" : "Contractors");
        contractButton.setText(sidebarCollapsed ? "📄" : "Contracts");
        inspectionButton.setText(sidebarCollapsed ? "🧾" : "Inspections");
        dashboardButton.setText(sidebarCollapsed ? "⌂" : "Dashboard");
    }
    private void setActiveButton(Button activeButton) {
        for (Button button : navButtons) {
            button.getStyleClass().remove("active");
        }
        activeButton.getStyleClass().add("active");
    }
    private void updateThemeButton() {
        themeToggleButton.setText(darkMode ? "☀" : "🌙");
    }
    private void loadModule(String resourceName) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/rentalsystem/" + resourceName));
            AnchorPane module = loader.load();
            contentPane.getChildren().setAll(module);
            AnchorPane.setTopAnchor(module, 0.0);
            AnchorPane.setBottomAnchor(module, 0.0);
            AnchorPane.setLeftAnchor(module, 0.0);
            AnchorPane.setRightAnchor(module, 0.0);
        } catch (IOException exception) {
            exception.printStackTrace();
        }
    }
}
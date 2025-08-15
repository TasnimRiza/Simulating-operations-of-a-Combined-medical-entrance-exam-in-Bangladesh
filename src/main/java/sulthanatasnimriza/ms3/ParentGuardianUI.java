package sulthanatasnimriza.ms3;

import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ParentGuardianUI
{
    @javafx.fxml.FXML
    private BorderPane bp;
    @javafx.fxml.FXML
    private AnchorPane ap;

    @javafx.fxml.FXML
    public void initialize() {
        loadPage("Home");
    }

    @javafx.fxml.FXML
    public void adminCardPG(Event event) {
        loadPage("AdmitCard");
    }

    @javafx.fxml.FXML
    public void setRemindersPG(Event event) {
        loadPage("SetReminders");
    }

    @javafx.fxml.FXML
    public void resultRankPG(Event event) {
        loadPage("ResultRank");
    }

    @javafx.fxml.FXML
    public void qualifiedInstitutionPG(Event event) {
        loadPage("QualifiedInstitutions");
    }

    @javafx.fxml.FXML
    public void paymentConfirmationPG(Event event) {
        loadPage("PaymentStatus");
    }

    @javafx.fxml.FXML
    public void registrationStatusPG(Event event) {
        loadPage("RegistrationStatus");
    }

    @javafx.fxml.FXML
    public void mockTestPerformancePG(Event event) {
        loadPage("MockPerformance");
    }

    @javafx.fxml.FXML
    public void importantNoticesPG(Event event) {
        loadPage("Notices");
    }

    @javafx.fxml.FXML
    public void logOut(Event event) {
        loadPage("Home");
    }

    @javafx.fxml.FXML
    public void home(Event event) {
        loadPage("Home");
    }

    private void loadPage(String page) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(page + ".fxml"));
            bp.setCenter(root);
        } catch (IOException e) {
            Logger.getLogger(ParentGuardianUI.class.getName()).log(Level.SEVERE, null, e);
        }
    }
}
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

public class PaymentOfficerController {

    @javafx.fxml.FXML
    private BorderPane bp;

    @javafx.fxml.FXML
    private AnchorPane ap;

    @javafx.fxml.FXML
    public void initialize() {
        // Optionally load a default page at startup
        loadPage("Pending-Payments");
    }

    @javafx.fxml.FXML
    public void sendConfirmation(Event event) {
        loadPage("Send-Confirmations");
    }

    @javafx.fxml.FXML
    public void handleRefunds(Event event) {
        loadPage("Handle-Refunds");
    }

    @javafx.fxml.FXML
    public void verifyReceipts(Event event) {
        loadPage("Verify-Receipts");
    }

    @javafx.fxml.FXML
    public void pendingPayment(Event event) {
        loadPage("Pending-Payments");
    }

    @javafx.fxml.FXML
    public void generateReport(Event event) {
        loadPage("Generate-Reports");
    }

    @javafx.fxml.FXML
    public void confirmStatus(Event event) {
        loadPage("Confirm-Status");
    }

    @javafx.fxml.FXML
    public void generateInvoices(Event event) {
        loadPage("Generate-Invoices");
    }

    @javafx.fxml.FXML
    public void paymentSummary(Event event) {
        loadPage("Payment-Summary");
    }

    private void loadPage(String page) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(page + ".fxml"));
            bp.setCenter(root);
        } catch (IOException e) {
            Logger.getLogger(PaymentOfficerController.class.getName()).log(Level.SEVERE, null, e);
        }

    }
}

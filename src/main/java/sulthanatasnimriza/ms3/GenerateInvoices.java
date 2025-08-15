package sulthanatasnimriza.ms3;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class GenerateInvoices {

    @FXML
    private TextField stdIDTF;
    @FXML
    private TextField transactionIDTF;
    @FXML
    private Button exportBTN;
    @FXML
    private Button invoiceGenerateBTN;
    @FXML
    private TableView<VerifiedPaymentData> verifiedPaymentTV;
    @FXML
    private TableColumn<VerifiedPaymentData, String> stdNameTC;
    @FXML
    private TableColumn<VerifiedPaymentData, String> stdIDTC;
    @FXML
    private TableColumn<VerifiedPaymentData, String> transactionIDTC;
    @FXML
    private TableColumn<VerifiedPaymentData, String> statusTC;
    @FXML
    private TableColumn<VerifiedPaymentData, LocalDate> dateTC;
    @FXML
    private TextArea messageTA;

    private final ObservableList<VerifiedPaymentData> paymentList = FXCollections.observableArrayList();

    // inner data class
    public static class VerifiedPaymentData {
        private final String studentName;
        private final String studentId;
        private final String transactionId;
        private final String status;
        private final LocalDate date;

        public VerifiedPaymentData(String studentName, String studentId, String transactionId, String status, LocalDate date) {
            this.studentName = studentName;
            this.studentId = studentId;
            this.transactionId = transactionId;
            this.status = status;
            this.date = date;
        }

        public String getStudentName() { return studentName; }
        public String getStudentId() { return studentId; }
        public String getTransactionId() { return transactionId; }
        public String getStatus() { return status; }
        public LocalDate getDate() { return date; }
    }

    @FXML
    public void initialize() {
        // link columns
        stdNameTC.setCellValueFactory(new PropertyValueFactory<>("studentName"));
        stdIDTC.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        transactionIDTC.setCellValueFactory(new PropertyValueFactory<>("transactionId"));
        statusTC.setCellValueFactory(new PropertyValueFactory<>("status"));
        dateTC.setCellValueFactory(new PropertyValueFactory<>("date"));

        // add dummy data
        paymentList.addAll(
                new VerifiedPaymentData("Fahim Hossain", "S101", "T2025A", "Verified", LocalDate.of(2025, 8, 10)),
                new VerifiedPaymentData("Rima Aktar", "S102", "T2025B", "Verified", LocalDate.of(2025, 8, 11)),
                new VerifiedPaymentData("Nayeem Sadi", "S103", "T2025C", "Verified", LocalDate.of(2025, 8, 12))
        );

        verifiedPaymentTV.setItems(paymentList);
    }

    @FXML
    public void generateInvoiceAndShowMessage(javafx.event.Event event) {
        String enteredId = stdIDTF.getText().trim();
        String enteredTxn = transactionIDTF.getText().trim();

        if (enteredId.isEmpty() || enteredTxn.isEmpty()) {
            messageTA.setText("Please enter both Student ID and Transaction ID.");
            return;
        }

        VerifiedPaymentData match = paymentList.stream()
                .filter(p -> p.getStudentId().equalsIgnoreCase(enteredId)
                        && p.getTransactionId().equalsIgnoreCase(enteredTxn))
                .findFirst()
                .orElse(null);

        if (match != null) {
            messageTA.setText("Invoice generated for:\n"
                    + "Student: " + match.getStudentName()
                    + "\nID: " + match.getStudentId()
                    + "\nTransaction: " + match.getTransactionId()
                    + "\nDate: " + match.getDate());
        } else {
            messageTA.setText("No verified payment found for the given ID and Transaction.");
        }
    }

    @FXML
    public void saveInvoiceOnLocalDiskAsPDF(javafx.event.Event event) {
        // Placeholder for export logic
        messageTA.setText("Exported invoice to local disk (simulated).");
    }
}

package sulthanatasnimriza.ms3;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class HandleRefunds {

    @FXML
    private TextField stdUDTF;
    @FXML
    private Button submitBTN;
    @FXML
    private ComboBox<String> statusTypeCB;
    @FXML
    private TextArea messageTA;

    @FXML
    private TableView<RefundRequestData> refundRequestTV;
    @FXML
    private TableColumn<RefundRequestData, String> stdIDTC;
    @FXML
    private TableColumn<RefundRequestData, String> stdNameTC;
    @FXML
    private TableColumn<RefundRequestData, String> transactionIDTC;
    @FXML
    private TableColumn<RefundRequestData, LocalDate> dateTC;
    @FXML
    private TableColumn<RefundRequestData, String> statusTC;

    private final ObservableList<RefundRequestData> refundList = FXCollections.observableArrayList();

    // Inner class as data model
    public static class RefundRequestData {
        private final String studentId;
        private final String studentName;
        private final String transactionId;
        private final LocalDate date;
        private String status;

        public RefundRequestData(String studentId, String studentName, String transactionId, LocalDate date, String status) {
            this.studentId = studentId;
            this.studentName = studentName;
            this.transactionId = transactionId;
            this.date = date;
            this.status = status;
        }

        public String getStudentId() { return studentId; }
        public String getStudentName() { return studentName; }
        public String getTransactionId() { return transactionId; }
        public LocalDate getDate() { return date; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
    }

    @FXML
    public void initialize() {
        stdIDTC.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        stdNameTC.setCellValueFactory(new PropertyValueFactory<>("studentName"));
        transactionIDTC.setCellValueFactory(new PropertyValueFactory<>("transactionId"));
        dateTC.setCellValueFactory(new PropertyValueFactory<>("date"));
        statusTC.setCellValueFactory(new PropertyValueFactory<>("status"));

        refundList.addAll(
                new RefundRequestData("S101", "Nadia Rahman", "TXR001", LocalDate.of(2025, 8, 10), "Pending"),
                new RefundRequestData("S102", "Arif Islam", "TXR002", LocalDate.of(2025, 8, 11), "Pending"),
                new RefundRequestData("S103", "Tanzim Ali", "TXR003", LocalDate.of(2025, 8, 12), "Pending")
        );

        refundRequestTV.setItems(refundList);

        statusTypeCB.setItems(FXCollections.observableArrayList("Approved", "Rejected"));
    }

    @FXML
    public void submitStatusType(javafx.event.Event event) {
        String enteredId = stdUDTF.getText().trim();
        String selectedStatus = statusTypeCB.getValue();

        if (enteredId.isEmpty()) {
            messageTA.setText("Please enter a Student ID.");
            return;
        }

        if (selectedStatus == null) {
            messageTA.setText("Please select a status (Approved/Rejected).");
            return;
        }

        RefundRequestData match = refundList.stream()
                .filter(data -> data.getStudentId().equalsIgnoreCase(enteredId))
                .findFirst()
                .orElse(null);

        if (match != null) {
            match.setStatus(selectedStatus);
            refundRequestTV.refresh();

            messageTA.setText("Refund request " + selectedStatus.toLowerCase() +
                    " for:\nStudent: " + match.getStudentName() +
                    "\nTransaction ID: " + match.getTransactionId() +
                    "\nDate: " + match.getDate());
        } else {
            messageTA.setText("No refund request found for Student ID: " + enteredId);
        }
    }
}

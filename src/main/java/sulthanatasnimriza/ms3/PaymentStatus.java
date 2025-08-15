package sulthanatasnimriza.ms3;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class PaymentStatus {

    @FXML
    private TableView<PaymentConfirmationData> paymentConfirmationTV;
    @FXML
    private TableColumn<PaymentConfirmationData, String> transactionIDTC;
    @FXML
    private TableColumn<PaymentConfirmationData, Double> amountPaidTC;
    @FXML
    private TableColumn<PaymentConfirmationData, LocalDate> dateTC;
    @FXML
    private TableColumn<PaymentConfirmationData, String> statusTC;

    private final ObservableList<PaymentConfirmationData> paymentList = FXCollections.observableArrayList();

    // Inner static class for table rows
    public static class PaymentConfirmationData {
        private final String transactionId;
        private final double amount;
        private final LocalDate date;
        private final String status;

        public PaymentConfirmationData(String transactionId, double amount, LocalDate date, String status) {
            this.transactionId = transactionId;
            this.amount = amount;
            this.date = date;
            this.status = status;
        }

        public String getTransactionId() { return transactionId; }
        public double getAmount() { return amount; }
        public LocalDate getDate() { return date; }
        public String getStatus() { return status; }
    }

    @FXML
    public void initialize() {
        transactionIDTC.setCellValueFactory(new PropertyValueFactory<>("transactionId"));
        amountPaidTC.setCellValueFactory(new PropertyValueFactory<>("amount"));
        dateTC.setCellValueFactory(new PropertyValueFactory<>("date"));
        statusTC.setCellValueFactory(new PropertyValueFactory<>("status"));

        // Add dummy data
        paymentList.addAll(
                new PaymentConfirmationData("TXN001", 1500.00, LocalDate.of(2025, 8, 1), "Confirmed"),
                new PaymentConfirmationData("TXN002", 1500.00, LocalDate.of(2025, 8, 3), "Pending"),
                new PaymentConfirmationData("TXN003", 1500.00, LocalDate.of(2025, 8, 5), "Confirmed")
        );

        paymentConfirmationTV.setItems(paymentList);
    }
}

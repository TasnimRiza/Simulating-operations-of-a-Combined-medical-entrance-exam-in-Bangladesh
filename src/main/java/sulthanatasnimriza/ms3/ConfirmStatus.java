package sulthanatasnimriza.ms3;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class ConfirmStatus {

    @FXML
    private TableView<ConfirmStatusData> paymentStatusTV;
    @FXML
    private TableColumn<ConfirmStatusData, String> stdIDTC;
    @FXML
    private TableColumn<ConfirmStatusData, String> transactionIDTC;
    @FXML
    private TableColumn<ConfirmStatusData, String> bankReceiptNumberTC;

    @FXML
    private TextField stdIDTF;
    @FXML
    private TextArea showMessageTA;
    @FXML
    private Button confirmBTN;

    private final ObservableList<ConfirmStatusData> dataList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        stdIDTC.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        transactionIDTC.setCellValueFactory(new PropertyValueFactory<>("transactionId"));
        bankReceiptNumberTC.setCellValueFactory(new PropertyValueFactory<>("bankReceipt"));

        // Add sample data
        dataList.addAll(
                new ConfirmStatusData("S101", "TXN8901", "RCPT123"),
                new ConfirmStatusData("S102", "TXN8902", "RCPT124"),
                new ConfirmStatusData("S103", "TXN8903", "RCPT125")
        );

        paymentStatusTV.setItems(dataList);
    }

    @FXML
    public void confirmAndShowMessage(javafx.event.Event event) {
        String inputId = stdIDTF.getText().trim();

        if (inputId.isEmpty()) {
            showMessageTA.setText("Please enter a Student ID.");
            return;
        }

        ConfirmStatusData match = dataList.stream()
                .filter(item -> item.getStudentId().equalsIgnoreCase(inputId))
                .findFirst()
                .orElse(null);

        if (match != null) {
            showMessageTA.setText("Payment confirmed for:\n"
                    + "Student ID: " + match.getStudentId() + "\n"
                    + "Transaction ID: " + match.getTransactionId() + "\n"
                    + "Bank Receipt: " + match.getBankReceipt());
        } else {
            showMessageTA.setText("No matching student ID found.");
        }
    }
}

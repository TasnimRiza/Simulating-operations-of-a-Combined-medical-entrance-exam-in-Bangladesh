package sulthanatasnimriza.ms3;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.stream.Collectors;

public class PendingPayments {

    @FXML
    private TableView<PendingPaymentData> pendingPaymentTV;
    @FXML
    private TableColumn<PendingPaymentData, String> stdIdTC;
    @FXML
    private TableColumn<PendingPaymentData, String> stdNameTC;
    @FXML
    private TableColumn<PendingPaymentData, Double> amountTC;
    @FXML
    private TableColumn<PendingPaymentData, String> statusTC;
    @FXML
    private TableColumn<PendingPaymentData, LocalDate> dateTC;

    @FXML
    private TextField studentIDTf;
    @FXML
    private DatePicker dateDp;
    @FXML
    private Button searchBTN;

    private final ObservableList<PendingPaymentData> dataList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        stdIdTC.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        stdNameTC.setCellValueFactory(new PropertyValueFactory<>("studentName"));
        amountTC.setCellValueFactory(new PropertyValueFactory<>("amount"));
        statusTC.setCellValueFactory(new PropertyValueFactory<>("status"));
        dateTC.setCellValueFactory(new PropertyValueFactory<>("date"));

        // Add sample data
        dataList.addAll(
                new PendingPaymentData("S101", "Ayesha Rahman", 1500.0, "Pending", LocalDate.of(2025, 8, 10)),
                new PendingPaymentData("S102", "Tariq Hossain", 2000.0, "Pending", LocalDate.of(2025, 8, 11)),
                new PendingPaymentData("S103", "Nusrat Jahan", 1800.0, "Pending", LocalDate.of(2025, 8, 12)),
                new PendingPaymentData("S104", "Rafiq Khan", 1800.0, "Pending", LocalDate.of(2025, 8, 12))
        );

        pendingPaymentTV.setItems(dataList);
    }

    @FXML
    public void searchFilter(javafx.event.Event event) {
        String enteredId = studentIDTf.getText().trim().toLowerCase();
        LocalDate selectedDate = dateDp.getValue();

        ObservableList<PendingPaymentData> filteredList = dataList.filtered(payment -> {
            boolean idMatches = enteredId.isEmpty() || payment.getStudentId().toLowerCase().contains(enteredId);
            boolean dateMatches = selectedDate == null || selectedDate.equals(payment.getDate());
            return idMatches && dateMatches;
        });

        pendingPaymentTV.setItems(filteredList);
    }
}

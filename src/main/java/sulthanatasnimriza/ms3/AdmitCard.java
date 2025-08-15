package sulthanatasnimriza.ms3;

import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class AdmitCard {

    @FXML
    private TextField dateTimeTF;
    @FXML
    private TextField ExamCentreTF;
    @FXML
    private TextField seatNumTF;
    @FXML
    private TextField admitCardStatusTF;
    @FXML
    private TextArea showCardDetailsTA;

    @FXML
    public void initialize() {
        // Sample admit card details
        admitCardStatusTF.setText("Ready");
        ExamCentreTF.setText("Dhaka Medical College");
        seatNumTF.setText("C-217");
        dateTimeTF.setText("2025-09-15, 10:00 AM");

        showCardDetailsTA.setText(
                "Admit Card\n" +
                        "------------\n" +
                        "Status: Ready\n" +
                        "Centre: Dhaka Medical College\n" +
                        "Seat No: C-217\n" +
                        "Date & Time: 2025-09-15, 10:00 AM\n"
        );
    }

    @FXML
    public void saveCardAndShowMessage(Event event) {
        // Simulate PDF export
        showCardDetailsTA.appendText("\nAdmit card has been exported as PDF successfully.");
    }
}

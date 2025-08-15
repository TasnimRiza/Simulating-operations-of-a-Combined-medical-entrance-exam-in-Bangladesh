package sulthanatasnimriza.ms3;

import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;

import java.time.LocalDate;

public class SetReminders {

    @FXML
    private DatePicker examDateDP;
    @FXML
    private Button confirmBTN;
    @FXML
    private CheckBox enableReminderCKB;
    @FXML
    private TextArea messageTA;

    @FXML
    public void initialize() {
        // Set default values if needed
        examDateDP.setValue(LocalDate.now().plusDays(7)); // Suggest a date 1 week ahead
    }

    @FXML
    public void confirmReminderAndShowMessage(Event event) {
        LocalDate selectedDate = examDateDP.getValue();

        if (selectedDate == null) {
            messageTA.setText("❌ Please select a valid exam date.");
            return;
        }

        if (enableReminderCKB.isSelected()) {
            messageTA.setText("✅ Reminder enabled for exam on " + selectedDate +
                    ".\nNotification will be sent 1 day before the exam.");
        } else {
            messageTA.setText("ℹ️ Reminder disabled.\nYou will not receive automatic notifications.");
        }
    }
}

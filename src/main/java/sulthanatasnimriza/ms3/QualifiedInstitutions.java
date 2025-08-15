package sulthanatasnimriza.ms3;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class QualifiedInstitutions {

    @FXML
    private TextField locationTF;
    @FXML
    private TableColumn<Institution, String> locationTC;
    @FXML
    private Button filterBTN;
    @FXML
    private TableColumn<Institution, String> eligibilityTC;
    @FXML
    private TableColumn<Institution, String> typeTC;
    @FXML
    private ComboBox<String> typeCB;
    @FXML
    private TableColumn<Institution, String> institutionsTC;
    @FXML
    private TextField examResultTF;
    @FXML
    private TableView<Institution> institutionListTV;
    @FXML
    private TextField totalMarkTF;

    private ObservableList<Institution> fullList = FXCollections.observableArrayList();

    public static class Institution {
        private final String name;
        private final String location;
        private final String eligibility;
        private final String type;

        public Institution(String name, String location, String eligibility, String type) {
            this.name = name;
            this.location = location;
            this.eligibility = eligibility;
            this.type = type;
        }

        public String getName() { return name; }
        public String getLocation() { return location; }
        public String getEligibility() { return eligibility; }
        public String getType() { return type; }
    }

    @FXML
    public void initialize() {
        // Sample data
        fullList.addAll(
                new Institution("Dhaka Medical College", "Dhaka", "Yes", "Public"),
                new Institution("Holy Family Medical", "Dhaka", "Yes", "Private"),
                new Institution("Rajshahi Medical College", "Rajshahi", "Yes", "Public"),
                new Institution("Popular Medical", "Dhaka", "No", "Private"),
                new Institution("Chittagong Medical", "Chattogram", "Yes", "Public")
        );

        institutionsTC.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getName()));
        locationTC.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getLocation()));
        eligibilityTC.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getEligibility()));
        typeTC.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getType()));

        institutionListTV.setItems(fullList);

        // Fill other fields
        totalMarkTF.setText("85");
        examResultTF.setText("Passed");

        typeCB.setItems(FXCollections.observableArrayList("Public", "Private"));
    }

    @FXML
    public void applyFilterOnTable(Event event) {
        String locationFilter = locationTF.getText().trim().toLowerCase();
        String typeFilter = typeCB.getValue();

        ObservableList<Institution> filtered = FXCollections.observableArrayList();

        for (Institution inst : fullList) {
            boolean match = true;
            if (!locationFilter.isEmpty() && !inst.getLocation().toLowerCase().contains(locationFilter)) {
                match = false;
            }
            if (typeFilter != null && !typeFilter.equalsIgnoreCase(inst.getType())) {
                match = false;
            }
            if (match) {
                filtered.add(inst);
            }
        }

        institutionListTV.setItems(filtered);
    }
}

package sulthanatasnimriza.ms3;

import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.util.Callback;

public class Notices {

    @FXML
    private TableView<Notice> tableNotices;
    @FXML
    private TableColumn<Notice, String> colTitle;
    @FXML
    private TableColumn<Notice, String> colDate;
    @FXML
    private TableColumn<Notice, Void> colAction;

    private ObservableList<Notice> noticeList = FXCollections.observableArrayList();

    public static class Notice {
        private final String title;
        private final String date;

        public Notice(String title, String date) {
            this.title = title;
            this.date = date;
        }

        public String getTitle() { return title; }
        public String getDate() { return date; }
    }

    @FXML
    public void initialize() {
        // Sample data
        noticeList.addAll(
                new Notice("Admit Card Available", "2025-08-10"),
                new Notice("Mock Test #3 Published", "2025-08-05"),
                new Notice("Exam Venue Changed", "2025-08-01")
        );

        colTitle.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().getTitle()));
        colDate.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().getDate()));

        colAction.setCellFactory(new Callback<TableColumn<Notice, Void>, TableCell<Notice, Void>>() {
            @Override
            public TableCell<Notice, Void> call(final TableColumn<Notice, Void> param) {
                return new TableCell<>() {
                    private final Button btn = new Button("View");

                    {
                        btn.setOnAction(event -> {
                            Notice selected = getTableView().getItems().get(getIndex());
                            Alert alert = new Alert(Alert.AlertType.INFORMATION);
                            alert.setTitle("Notice Details");
                            alert.setHeaderText(selected.getTitle());
                            alert.setContentText("Published on: " + selected.getDate() + "\n\nThis notice was sent via email/SMS and is also available here for your reference.");
                            alert.showAndWait();
                        });
                    }

                    @Override
                    protected void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);
                        setGraphic(empty ? null : btn);
                    }
                };
            }
        });

        tableNotices.setItems(noticeList);
    }
}

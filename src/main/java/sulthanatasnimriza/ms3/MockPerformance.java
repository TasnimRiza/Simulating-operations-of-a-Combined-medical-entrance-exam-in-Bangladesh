package sulthanatasnimriza.ms3;

import javafx.fxml.FXML;
import javafx.scene.chart.*;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class MockPerformance {

    @FXML
    private TableView<MockTest> tableMockTests;
    @FXML
    private TableColumn<MockTest, String> colDate;
    @FXML
    private TableColumn<MockTest, String> colSubject;
    @FXML
    private TableColumn<MockTest, Integer> colScore;
    @FXML
    private TableColumn<MockTest, String> colTimeTaken;

    @FXML
    private LineChart<String, Number> lineChartScores;
    @FXML
    private BarChart<String, Number> barChartSubjects;

    @FXML
    public void initialize() {
        // 1. Sample data
        ObservableList<MockTest> testData = FXCollections.observableArrayList(
                new MockTest("2025-07-01", "Biology", 78, "25 min"),
                new MockTest("2025-07-01", "Physics", 65, "30 min"),
                new MockTest("2025-07-08", "Biology", 82, "24 min"),
                new MockTest("2025-07-08", "Physics", 70, "28 min"),
                new MockTest("2025-07-15", "Biology", 90, "22 min"),
                new MockTest("2025-07-15", "Physics", 75, "27 min")
        );

        // 2. Set up table columns
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colSubject.setCellValueFactory(new PropertyValueFactory<>("subject"));
        colScore.setCellValueFactory(new PropertyValueFactory<>("score"));
        colTimeTaken.setCellValueFactory(new PropertyValueFactory<>("timeTaken"));

        tableMockTests.setItems(testData);

        // 3. Line chart: average scores over time
        XYChart.Series<String, Number> lineSeries = new XYChart.Series<>();
        lineSeries.setName("Average Score");

        // compute average score per date
        testData.stream()
                .map(MockTest::getDate)
                .distinct()
                .forEach(date -> {
                    double avg = testData.stream()
                            .filter(t -> t.getDate().equals(date))
                            .mapToInt(MockTest::getScore)
                            .average().orElse(0);
                    lineSeries.getData().add(new XYChart.Data<>(date, avg));
                });

        lineChartScores.getData().add(lineSeries);

        // 4. Bar chart: latest subject-wise score
        XYChart.Series<String, Number> barSeries = new XYChart.Series<>();
        barSeries.setName("Latest Test");

        testData.stream()
                .map(MockTest::getSubject)
                .distinct()
                .forEach(subject -> {
                    MockTest latest = testData.stream()
                            .filter(t -> t.getSubject().equals(subject))
                            .reduce((first, second) -> second) // get last occurrence
                            .orElse(null);
                    if (latest != null) {
                        barSeries.getData().add(new XYChart.Data<>(subject, latest.getScore()));
                    }
                });

        barChartSubjects.getData().add(barSeries);
    }

    // Nested static class for TableView model
    public static class MockTest {
        private final String date;
        private final String subject;
        private final int score;
        private final String timeTaken;

        public MockTest(String date, String subject, int score, String timeTaken) {
            this.date = date;
            this.subject = subject;
            this.score = score;
            this.timeTaken = timeTaken;
        }

        public String getDate() { return date; }
        public String getSubject() { return subject; }
        public int getScore() { return score; }
        public String getTimeTaken() { return timeTaken; }
    }
}

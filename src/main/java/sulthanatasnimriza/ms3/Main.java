package sulthanatasnimriza.ms3;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("ParentGuardianUI.fxml")); // Or your main layout FXML
        Scene scene = new Scene(root);
        primaryStage.setTitle("Medical Entrance System - Parent and Guardian");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

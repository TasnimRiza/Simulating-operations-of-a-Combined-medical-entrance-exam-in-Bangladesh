module sulthanatasnimriza.ms3 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.logging;
    requires jdk.jfr;


    opens sulthanatasnimriza.ms3 to javafx.fxml;
    exports sulthanatasnimriza.ms3;
}
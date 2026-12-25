module com.example.z1_try2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.z1_try2 to javafx.fxml;
    exports com.example.z1_try2;
}
module com.example.z1_try1 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.z1_try1 to javafx.fxml;
    exports com.example.z1_try1;
}
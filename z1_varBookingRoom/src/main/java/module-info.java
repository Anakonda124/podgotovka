module com.example.z1_varbookingroom {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.z1_varbookingroom to javafx.fxml;
    exports com.example.z1_varbookingroom;
}
module com.example.z1_varregcar {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.z1_varregcar to javafx.fxml;
    exports com.example.z1_varregcar;
}
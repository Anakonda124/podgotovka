module com.example.z1_var1addproduct {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.z1_var1addproduct to javafx.fxml;
    exports com.example.z1_var1addproduct;
}
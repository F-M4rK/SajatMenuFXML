module com.example.sajatmenufxml {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.sajatmenufxml to javafx.fxml;
    exports com.example.sajatmenufxml;
}
module com.example.painterwithcolorchooser {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.painterwithcolorchooser to javafx.fxml;
    exports com.example.painterwithcolorchooser;
}
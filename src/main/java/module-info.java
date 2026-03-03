module fr.btsciel.binding {
    requires javafx.controls;
    requires javafx.fxml;


    opens fr.btsciel.binding to javafx.fxml;
    exports fr.btsciel.binding;
}
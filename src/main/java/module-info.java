module com.quinteros.bibliotecamunicipal {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires java.sql;

    opens com.quinteros.bibliotecamunicipal to javafx.fxml;
    exports com.quinteros.bibliotecamunicipal;
    exports com.quinteros.bibliotecamunicipal.controller;
    opens com.quinteros.bibliotecamunicipal.controller to javafx.fxml;
}
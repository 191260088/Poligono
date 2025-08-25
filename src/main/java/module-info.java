module com.cinthiasystems.poligono {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.cinthiasystems.poligono to javafx.fxml;
    exports com.cinthiasystems.poligono;
    exports com.cinthiasystems.poligono.Controller;
    opens com.cinthiasystems.poligono.Controller to javafx.fxml;
}
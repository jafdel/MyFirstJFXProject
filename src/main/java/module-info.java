module org.javafx.myfirstjfxproject {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;
    requires java.sql;

    opens org.javafx.myfirstjfxproject to javafx.fxml;
    exports org.javafx.myfirstjfxproject;
}
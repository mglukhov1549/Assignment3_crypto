/**
 * 
 */
/**
 * 
 */
module Assignment3 {

    requires javafx.controls;
    requires javafx.fxml;

    opens pack to javafx.fxml, javafx.graphics;
    exports pack;

    requires org.junit.jupiter.api;
}
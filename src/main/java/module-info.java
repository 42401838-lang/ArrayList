module teoria.hotelmanager_arraylist {
    requires javafx.controls;
    requires javafx.fxml;

    opens teoria.hotelmanager_arraylist to javafx.fxml;
    exports teoria.hotelmanager_arraylist;
}

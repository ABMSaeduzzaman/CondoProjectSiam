module play.one.condoprojectsiam {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;



    opens play.one.condoprojectsiam to javafx.fxml;
    opens Resident to javafx.fxml;
    opens Security to javafx.fxml;
    opens ResidentFXML to javafx.fxml;
    opens SecurityFXML to javafx.fxml;

    exports play.one.condoprojectsiam;
}
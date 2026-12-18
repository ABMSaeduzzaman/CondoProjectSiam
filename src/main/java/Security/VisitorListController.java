package Security;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class VisitorListController
{
    @javafx.fxml.FXML
    private Label visitorListOutputLabel;

    @javafx.fxml.FXML
    public void initialize() {

        visitorListOutputLabel.setText
                ("Visitor Name   Visitor Number Visitor Address    Entry Time" + "\n" +
                "Adnan Rahman    01/101/01         Gulshan           9:00 AM" + "\n" +
                "Fatima Begum     01/101/02        Baridhara          9:05 AM" + "\n" +
                "Fatima Begum     01/101/02        Baridhara          9:05 AM" + "\n" +
                "Mohammad Ali    01/102/01          Mirpur            9:15 AM" + "\n" +
                "Shabnam Khan    01/103/01        Dhanmondi       9:30 AM" + "\n" +
                "Syedul Islam       02/201/01         Uttara               9:45 AM" + "\n" +
                "Rokeya Ahmed    02/201/02     Bashundhara      10:00 AM" + "\n" +
                "Kabir Hossain      03/301/01          Wari               10:05 AM" + "\n");

    }

    @javafx.fxml.FXML
    public void returnOnClick(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/play/one/condoprojectsiam/securityDashboard.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        //Stage stage = new Stage();
        stage.setTitle("Security Dashboard");
        stage.setScene(scene);
        stage.show();

    }
}
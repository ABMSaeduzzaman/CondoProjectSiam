package Security;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class SendingAlertController
{
    @javafx.fxml.FXML
    private TextField residentNameTF;
    @javafx.fxml.FXML
    private Label alertOutputLabel;
    @javafx.fxml.FXML
    private TextField apartmentNoTF;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void retunOnClick(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/play/one/condoprojectsiam/securityDashboard.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        //Stage stage = new Stage();
        stage.setTitle("Security Dashboard");
        stage.setScene(scene);
        stage.show();

    }

    @javafx.fxml.FXML
    public void sendAlertOnClick(ActionEvent actionEvent) {

        if(residentNameTF.getText().trim().isEmpty() && apartmentNoTF.getText().trim().isEmpty()) {
            alertOutputLabel.setText("Please Enter Name and No");
        }
        else {alertOutputLabel.setText("Alert Has Been Sent!");}
    }
}
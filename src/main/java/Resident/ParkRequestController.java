package Resident;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class ParkRequestController
{
    @javafx.fxml.FXML
    private TextField parkingSlotNoTF;
    @javafx.fxml.FXML
    private TextField parkRequestResidentNameTF;
    @javafx.fxml.FXML
    private Label parkRequestOutputLabel;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void retunOnClick(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/play/one/condoprojectsiam/residentDashboard.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        //Stage stage = new Stage();
        stage.setTitle("Resident Dashboard");
        stage.setScene(scene);
        stage.show();

    }

    @javafx.fxml.FXML
    public void sendParkRequestOnClick(ActionEvent actionEvent) {

        String residentName = parkRequestResidentNameTF.getText();
        String slotNo = parkingSlotNoTF.getText();

        if(residentName.equals("ABM Saeduzzaman") && slotNo.equals("14BC")) {
            parkRequestOutputLabel.setText("Your parking request for that slot has been sent!");}
    }

    }

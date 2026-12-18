package Resident;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class BillController
{
    @javafx.fxml.FXML
    private TextField billerIDTF;
    @javafx.fxml.FXML
    private TextField billResidentNameTF;
    @javafx.fxml.FXML
    private Label maintenanceBillOutputLabel;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void showMaintenaceBillOnClick(ActionEvent actionEvent) {

        String ResidentName = billResidentNameTF.getText();
        String ID = billerIDTF.getText();

        if(ResidentName.equals("ABM Saeduzzaman") && ID.equals("10020030")) {
            maintenanceBillOutputLabel.setText("Your bill is 50,000 taka");}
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
}

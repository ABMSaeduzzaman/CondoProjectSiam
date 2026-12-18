package play.one.condoprojectsiam;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class ResidentController {
    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void logOutOnClick(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("userOption.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        //Stage stage = new Stage();
        stage.setTitle("Options");
        stage.setScene(scene);
        stage.show();

    }

    @javafx.fxml.FXML
    public void viewParkRequestOnClick(ActionEvent actionEvent) throws IOException{

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/ResidentFXML/ParkRequest.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        //Stage stage = new Stage();
        stage.setTitle("Request Parking");
        stage.setScene(scene);
        stage.show();
    }

    @javafx.fxml.FXML
    public void payBillOnClick(ActionEvent actionEvent) throws IOException{

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/ResidentFXML/PayBill.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        //Stage stage = new Stage();
        stage.setTitle("Pay Maintenance Bill");
        stage.setScene(scene);
        stage.show();

    }

    @javafx.fxml.FXML
    public void viewBillOnClick(ActionEvent actionEvent) throws IOException{

        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/ResidentFXML/Bill.fxml")
        );
        Scene scene = new Scene(fxmlLoader.load());

        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setTitle("View Maintenance Bill");
        stage.setScene(scene);
        stage.show();

    }

    @javafx.fxml.FXML
    public void viewComplaintOnClick(ActionEvent actionEvent) throws IOException{

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/ResidentFXML/ViewComplaint.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        //Stage stage = new Stage();
        stage.setTitle("View Complaint Status");
        stage.setScene(scene);
        stage.show();

    }

    @javafx.fxml.FXML
    public void submitOnClick(ActionEvent actionEvent) throws IOException{

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/ResidentFXML/SubmitComplaint.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        //Stage stage = new Stage();
        stage.setTitle("Complaint Box");
        stage.setScene(scene);
        stage.show();

    }

    @javafx.fxml.FXML
    public void viewApartDetailsOnClick(ActionEvent actionEvent) throws IOException{

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/ResidentFXML/ApartDetails.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        //Stage stage = new Stage();
        stage.setTitle("Apartment Details");
        stage.setScene(scene);
        stage.show();

    }

    @javafx.fxml.FXML
    public void viewNoticeOnClcik(ActionEvent actionEvent) throws IOException{

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/ResidentFXML/Notice.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        //Stage stage = new Stage();
        stage.setTitle("Notice");
        stage.setScene(scene);
        stage.show();

    }

}





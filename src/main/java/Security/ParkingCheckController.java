package Security;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import play.one.condoprojectsiam.ParkingClass;
import play.one.condoprojectsiam.VisitorClass;

import java.io.IOException;
import java.util.ArrayList;

public class ParkingCheckController
{
    @javafx.fxml.FXML
    private TableColumn parkingStatusCol;
    @javafx.fxml.FXML
    private Label CheckParkingOutputlabel;
    @javafx.fxml.FXML
    private TableColumn residentNameCol;
    @javafx.fxml.FXML
    private TableView parkingDetailTV;
    @javafx.fxml.FXML
    private TableColumn carNameCol;
    @javafx.fxml.FXML
    private TableColumn vacancyCol;
    @javafx.fxml.FXML
    private TextField parkedTF;
    @javafx.fxml.FXML
    private TextField parkingResidentNameTF;
    @javafx.fxml.FXML
    private TextField vacancyTF;
    @javafx.fxml.FXML
    private TextField parkingCarNameTF;

    @javafx.fxml.FXML
    public void initialize() {

        residentNameCol.setCellValueFactory(new PropertyValueFactory<>("residentName"));
        carNameCol.setCellValueFactory(new PropertyValueFactory<>("carName"));
        parkingStatusCol.setCellValueFactory(new PropertyValueFactory<>("parked"));
        vacancyCol.setCellValueFactory(new PropertyValueFactory<>("vacancy"));

    }

    @javafx.fxml.FXML
    public void showCheckedDetailsOnClick(ActionEvent actionEvent) {

        parkingDetailTV.getItems().clear();
        parkingDetailTV.getItems().addAll(checkParkingList);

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

    ArrayList<ParkingClass> checkParkingList = new ArrayList<>();

    @javafx.fxml.FXML
    public void checkParkOnClick(ActionEvent actionEvent) {

        if(parkingResidentNameTF.getText().trim().isEmpty()){
            CheckParkingOutputlabel.setText("Enter a Resident Name");
        }
        if(parkingCarNameTF.getText().trim().isEmpty()){
            CheckParkingOutputlabel.setText("Enter a car name");
        }
        if(parkedTF.getText().trim().isEmpty()){
            CheckParkingOutputlabel.setText("Enter the parking status");
        }
        if(vacancyTF.getText().trim().isEmpty()){
            CheckParkingOutputlabel.setText("Enter the vacancy status");
        }

        for(ParkingClass pc : checkParkingList){

            if (pc.getResidentName().equals(parkingResidentNameTF.getText())){
                CheckParkingOutputlabel.setText("This name exist, please enter other name");
            }
            if (pc.getCarName().equals(parkingCarNameTF.getText())){
                CheckParkingOutputlabel.setText("This name exist, please enter other name");
            } if (pc.getParked().equals(parkedTF.getText())){
                CheckParkingOutputlabel.setText("This status exist, please enter other status");
            }
            if (pc.getVacancy().equals(vacancyTF.getText())){
                CheckParkingOutputlabel.setText("This status exist, please enter other status");
            }
        }

        String residentName = parkingResidentNameTF.getText();
        String carName = parkingCarNameTF.getText();
        String parked = parkedTF.getText();
        String vacancy = vacancyTF.getText();

        ParkingClass pc = new ParkingClass(residentName, carName, parked, vacancy);

        checkParkingList.add(pc);

    }

    @javafx.fxml.FXML
    public void clearCheckParkingTVOnClick(ActionEvent actionEvent) {
        parkingDetailTV.getItems().clear();
    }
}
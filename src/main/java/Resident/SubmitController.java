package Resident;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import play.one.condoprojectsiam.SubmitComplaintController;
import play.one.condoprojectsiam.VisitorClass;

import java.io.IOException;
import java.util.ArrayList;

public class SubmitController
{
    @javafx.fxml.FXML
    private TextField complaintTopicTF;
    @javafx.fxml.FXML
    private Label complaintOutputlabel;
    @javafx.fxml.FXML
    private TextField complaintEntryTimeTF;
    @javafx.fxml.FXML
    private TableView complaintDetailTV;
    @javafx.fxml.FXML
    private TextField complaintApartmentNoTF;
    @javafx.fxml.FXML
    private TableColumn complaintApartmentNoCol;
    @javafx.fxml.FXML
    private TableColumn complaintEntryTimeCol;
    @javafx.fxml.FXML
    private TextField complaintResidentNameTF;
    @javafx.fxml.FXML
    private TableColumn complaintResidentNameCol;
    @javafx.fxml.FXML
    private TableColumn complaintTopicCol;

    @javafx.fxml.FXML
    public void initialize() {

        complaintResidentNameCol.setCellValueFactory(new PropertyValueFactory<>("residentName"));
        complaintApartmentNoCol.setCellValueFactory(new PropertyValueFactory<>("apartmentNo"));
        complaintTopicCol.setCellValueFactory(new PropertyValueFactory<>("complaintTopic"));
        complaintEntryTimeCol.setCellValueFactory(new PropertyValueFactory<>("complaintTime"));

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
    public void showComplaintDetailsOnClick(ActionEvent actionEvent) {

        complaintDetailTV.getItems().clear();
        complaintDetailTV.getItems().addAll(submitComplaintList);

    }

    ArrayList<SubmitComplaintController> submitComplaintList = new ArrayList<>();

    @javafx.fxml.FXML
    public void addComplaintOnClick(ActionEvent actionEvent) {

        if(complaintResidentNameTF.getText().trim().isEmpty()){
            complaintOutputlabel.setText("Enter a resident Name");
        }
        if(complaintApartmentNoTF.getText().trim().isEmpty()){
            complaintOutputlabel.setText("Enter a apartment Number");
        }
        if(complaintTopicTF.getText().trim().isEmpty()){
            complaintOutputlabel.setText("Enter a complaint topic");
        }
        if(complaintEntryTimeTF.getText().trim().isEmpty()){
            complaintOutputlabel.setText("Enter a complaint entry Time");
        }

        for(SubmitComplaintController sbc : submitComplaintList){

            if (sbc.getResidentName().equals(complaintResidentNameTF.getText())){
                complaintOutputlabel.setText("This name exist, please enter other name");
            }
            if (sbc.getApartmentNo().equals(complaintApartmentNoTF.getText())){
                complaintOutputlabel.setText("This number exist, please enter other number");
            } if (sbc.getComplaintTopic().equals(complaintTopicTF.getText())){
                complaintOutputlabel.setText("This topic exist, please enter other topic");
            }
            if (sbc.getComplaintTime().equals(complaintEntryTimeTF.getText())){
                complaintOutputlabel.setText("This time exist, please enter other time");
            }
        }

        String residentName = complaintResidentNameTF.getText();
        String apartmentNo = complaintApartmentNoTF.getText();
        String complaintTopic = complaintTopicTF.getText();
        String complaintTime = complaintEntryTimeTF.getText();

        SubmitComplaintController sbc = new SubmitComplaintController(residentName, apartmentNo, complaintTopic, complaintTime);

        submitComplaintList.add(sbc);

    }

    @javafx.fxml.FXML
    public void clearComplaintTVOnClick(ActionEvent actionEvent) {
        complaintDetailTV.getItems().clear();
    }
}












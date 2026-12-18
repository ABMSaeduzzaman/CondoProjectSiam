package Security;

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
import play.one.condoprojectsiam.VisitorClass;

import java.io.IOException;
import java.util.ArrayList;

public class AddVisitorController
{
    @javafx.fxml.FXML
    private TableColumn numberCol;
    @javafx.fxml.FXML
    private TextField visitorAddressTF;
    @javafx.fxml.FXML
    private TableColumn addressCol;
    @javafx.fxml.FXML
    private TextField timeTF;
    @javafx.fxml.FXML
    private TableView visitorDetailTV;
    @javafx.fxml.FXML
    private TextField visitorNumberTF;
    @javafx.fxml.FXML
    private TextField visitorNameTF;
    @javafx.fxml.FXML
    private TableColumn nameCol;
    @javafx.fxml.FXML
    private TableColumn timeCol;
    @javafx.fxml.FXML
    private Label visitorOutputlabel;

    @javafx.fxml.FXML
    public void initialize() {

        nameCol.setCellValueFactory(new PropertyValueFactory<>("visitorName"));
        numberCol.setCellValueFactory(new PropertyValueFactory<>("visitorNumber"));
        addressCol.setCellValueFactory(new PropertyValueFactory<>("visitorAddress"));
        timeCol.setCellValueFactory(new PropertyValueFactory<>("entryTime"));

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
    public void showDetailsOnClick(ActionEvent actionEvent) {

        visitorDetailTV.getItems().clear();
        visitorDetailTV.getItems().addAll(addVisitorList);

    }

    ArrayList<VisitorClass> addVisitorList = new ArrayList<>();


    @javafx.fxml.FXML
    public void addVisitorOnClick(ActionEvent actionEvent) {

        if(visitorNameTF.getText().trim().isEmpty()){
            visitorOutputlabel.setText("Enter a Visitor Name");
        }
        if(visitorNumberTF.getText().trim().isEmpty()){
            visitorOutputlabel.setText("Enter a Visitor Number");
        }
        if(visitorAddressTF.getText().trim().isEmpty()){
            visitorOutputlabel.setText("Enter a Visitor address");
        }
        if(timeTF.getText().trim().isEmpty()){
            visitorOutputlabel.setText("Enter a Visitor Entry Time");
        }

        for(VisitorClass vc : addVisitorList){

            if (vc.getVisitorName().equals(visitorNameTF.getText())){
                visitorOutputlabel.setText("This name exist, please enter other name");
            }
            if (vc.getVisitorNumber().equals(visitorNumberTF.getText())){
                visitorOutputlabel.setText("This name exist, please enter other number");
            } if (vc.getVisitorAddress().equals(visitorAddressTF.getText())){
                visitorOutputlabel.setText("This name exist, please enter other address");
            }
            if (vc.getEntryTime().equals(timeTF.getText())){
                visitorOutputlabel.setText("This name exist, please enter other time");
            }
        }

        String visitorName = visitorNameTF.getText();
        String visitorNumber = visitorNumberTF.getText();
        String visitorAddress = visitorAddressTF.getText();
        String entryTime = timeTF.getText();

        VisitorClass vc = new VisitorClass(visitorName,visitorNumber,visitorAddress,entryTime);

        addVisitorList.add(vc);

    }

    @javafx.fxml.FXML
    public void clearAddVisitorTVOnClick(ActionEvent actionEvent) {
        visitorDetailTV.getItems().clear();
    }
}
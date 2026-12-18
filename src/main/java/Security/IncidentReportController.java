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
import play.one.condoprojectsiam.ReportClass;
import play.one.condoprojectsiam.VisitorClass;

import java.io.IOException;
import java.util.ArrayList;

public class IncidentReportController
{
    @javafx.fxml.FXML
    private TableColumn incidentCol;
    @javafx.fxml.FXML
    private TextField incidentTF;
    @javafx.fxml.FXML
    private TextField securityIDTF;
    @javafx.fxml.FXML
    private TableColumn securityNameCol;
    @javafx.fxml.FXML
    private TextField incidentTimeTF;
    @javafx.fxml.FXML
    private TableColumn incidentTimeCol;
    @javafx.fxml.FXML
    private TextField securityNameTF;
    @javafx.fxml.FXML
    private TableView incidentReportDetailsTV;
    @javafx.fxml.FXML
    private TableColumn securityIDCol;
    @javafx.fxml.FXML
    private Label incidentOutputlabel;

    @javafx.fxml.FXML
    public void initialize() {

        securityIDCol.setCellValueFactory(new PropertyValueFactory<>("securityID"));
        securityNameCol.setCellValueFactory(new PropertyValueFactory<>("securityName"));
        incidentCol.setCellValueFactory(new PropertyValueFactory<>("incident"));
        incidentTimeCol.setCellValueFactory(new PropertyValueFactory<>("incidentTime"));

    }

    ArrayList<ReportClass> incidentReportList = new ArrayList<>();

    @javafx.fxml.FXML
    public void addReportOnClick(ActionEvent actionEvent) {

        if(securityIDTF.getText().trim().isEmpty()){
            incidentOutputlabel.setText("Enter a Security ID");
        }
        if(securityNameTF.getText().trim().isEmpty()){
            incidentOutputlabel.setText("Enter a Security Number");
        }
        if(incidentTF.getText().trim().isEmpty()){
            incidentOutputlabel.setText("Enter the incident");
        }
        if(incidentTimeTF.getText().trim().isEmpty()){
            incidentOutputlabel.setText("Enter the incident Time");
        }

        for(ReportClass rc : incidentReportList){

            if (rc.getSecurityID().equals(securityIDTF.getText())){
                incidentOutputlabel.setText("This ID exist, please enter other ID");
            }
            if (rc.getSecurityName().equals(securityNameTF.getText())){
                incidentOutputlabel.setText("This name exist, please enter other number");
            } if (rc.getIncident().equals(incidentTF.getText())){
                incidentOutputlabel.setText("This incident exist, please enter other incident");
            }
            if (rc.getIncidentTime().equals(incidentTimeTF.getText())){
                incidentOutputlabel.setText("This time already exist, please enter other time");
            }
        }

        String securityID = securityIDTF.getText();
        String securityName = securityNameTF.getText();
        String incident = incidentTF.getText();
        String incidentTime = incidentTimeTF.getText();

        ReportClass rc = new ReportClass(securityID,securityName,incident,incidentTime);

        incidentReportList.add(rc);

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
    public void showReportDetailsOnClick(ActionEvent actionEvent) {

        incidentReportDetailsTV.getItems().clear();
        incidentReportDetailsTV.getItems().addAll(incidentReportList);

    }

    @javafx.fxml.FXML
    public void clearIncidentReportTVOnClick(ActionEvent actionEvent) {
        incidentReportDetailsTV.getItems().clear();

    }
}
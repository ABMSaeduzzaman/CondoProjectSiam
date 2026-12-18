package Resident;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import play.one.condoprojectsiam.PayMaintenanceBillClass;
import play.one.condoprojectsiam.VisitorClass;

import java.io.IOException;
import java.util.ArrayList;

public class PayBillController
{
    @javafx.fxml.FXML
    private TableColumn payBillResidentNameCol;
    @javafx.fxml.FXML
    private TextField payBillAmountTF;
    @javafx.fxml.FXML
    private TextField payBillApartmentNoTF;
    @javafx.fxml.FXML
    private TableColumn payBillAmountCol;
    @javafx.fxml.FXML
    private TextField payBillResidentNameTF;
    @javafx.fxml.FXML
    private TableColumn payBillApartmentNoCol;
    @javafx.fxml.FXML
    private TableColumn payBillStatusCol;
    @javafx.fxml.FXML
    private TableView payBillTV;
    @javafx.fxml.FXML
    private TextField payBillPaidStatusTF;
    @javafx.fxml.FXML
    private Label payMaintenenceBillOutputLabel;

    @javafx.fxml.FXML
    public void initialize() {

        payBillResidentNameCol.setCellValueFactory(new PropertyValueFactory<>("residentName"));
        payBillApartmentNoCol.setCellValueFactory(new PropertyValueFactory<>("apartmentNo"));
        payBillAmountCol.setCellValueFactory(new PropertyValueFactory<>("billAmount"));
        payBillStatusCol.setCellValueFactory(new PropertyValueFactory<>("paidStatus"));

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

    ArrayList<PayMaintenanceBillClass> payMaintenanceBillList = new ArrayList<>();

    @javafx.fxml.FXML
    public void payBillOnClick(ActionEvent actionEvent) {

        if(payBillResidentNameTF.getText().trim().isEmpty()){
            payMaintenenceBillOutputLabel.setText("Enter a Resident Name");
        }
        if(payBillApartmentNoTF.getText().trim().isEmpty()){
            payMaintenenceBillOutputLabel.setText("Enter a Apartment Number");
        }
        if(payBillAmountTF.getText().trim().isEmpty()){
            payMaintenenceBillOutputLabel.setText("Enter a amount");
        }
        if(payBillPaidStatusTF.getText().trim().isEmpty()){
            payMaintenenceBillOutputLabel.setText("Enter the paid Status");
        }

        for(PayMaintenanceBillClass pbc : payMaintenanceBillList){

            if (pbc.getResidentName().equals(payBillResidentNameTF.getText())){
                payMaintenenceBillOutputLabel.setText("This name exist, please enter other name");
            }
            if (pbc.getApartmentNo().equals(payBillApartmentNoTF.getText())){
                payMaintenenceBillOutputLabel.setText("This number exist, please enter other number");
            } if (pbc.getBillAmount().equals(payBillAmountTF.getText())){
                payMaintenenceBillOutputLabel.setText("This bill exist, please enter other bill");
            }
            if (pbc.getPaidStatus().equals(payBillPaidStatusTF.getText())){
                payMaintenenceBillOutputLabel.setText("This status exist, please enter other status");
            }
        }

        String residentName = payBillResidentNameTF.getText();
        String apartmentNo = payBillApartmentNoTF.getText();
        String billAmount = payBillAmountTF.getText();
        String paidStatus = payBillPaidStatusTF.getText();

        PayMaintenanceBillClass pbc = new PayMaintenanceBillClass(residentName,apartmentNo,billAmount,paidStatus);

        payMaintenanceBillList.add(pbc);

    }

    @javafx.fxml.FXML
    public void showPayBillDetailsOnClick(ActionEvent actionEvent) {

        payBillTV.getItems().clear();
        payBillTV.getItems().addAll(payMaintenanceBillList);
    }

    @javafx.fxml.FXML
    public void clearPayBillTVOnClick(ActionEvent actionEvent) {
        payBillTV.getItems().clear();
    }
}
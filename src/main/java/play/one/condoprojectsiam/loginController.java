package play.one.condoprojectsiam;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class loginController
{
    @javafx.fxml.FXML
    private TextField userIDTF;
    @javafx.fxml.FXML
    private TextField passwordTF;
    @javafx.fxml.FXML
    private Label outputLabelLogin;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void loginOnClick(ActionEvent actionEvent) throws IOException {

        String ID = userIDTF.getText();
        String password = passwordTF.getText();

        if(ID.equals("2310826") && password.equals("FromCSEDept")) {

            outputLabelLogin.setText("Welcome A.B.M");

            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("userOption.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            //Stage stage = new Stage();
            stage.setTitle("Options");
            stage.setScene(scene);
            stage.show();

            // EXTRA
            //Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            //Node button = (Node) actionEvent.getSource();
            //Scene oldscene = button.getScene();
            //Stage stage1 = (Stage) oldscene.getWindow();

        }
        else {
            outputLabelLogin.setText("Invalid login");
        }


    }
}
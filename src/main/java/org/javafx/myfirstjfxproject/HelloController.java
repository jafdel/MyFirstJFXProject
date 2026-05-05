package org.javafx.myfirstjfxproject;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import uk.example.movies.auth.Authenticator;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Scanner;

public class HelloController {
    @FXML
    private Button btnLogin;
    @FXML
    private Button btnClear;
    @FXML
    private TextField txtEmail;
    @FXML
    private TextField txtPassword;

    @FXML
    protected void onLoginButtonClick() throws SQLException, IOException {
        if (Authenticator.login(new Scanner(System.in), txtEmail.getText(), txtPassword.getText())) {
            FXMLLoader fxmlloader = new FXMLLoader(HelloApplication.class.getResource("new-view.fxml"));
            Scene scene = new Scene(fxmlloader.load(), 620, 340);
            Stage stage = new Stage();
            stage.setTitle(txtEmail.getText() + " - Your account");
            stage.setScene(scene);
            stage.show();
        }
    }

    public void onClearButtonClick(ActionEvent actionEvent) {
        txtEmail.setText("");
        txtPassword.setText("");
    }

    public void onTextEdited() {
        if (!txtEmail.getText().isBlank() && !txtPassword.getText().isBlank())
            btnLogin.setDisable(false);
        else
            btnLogin.setDisable(true);
    }
}

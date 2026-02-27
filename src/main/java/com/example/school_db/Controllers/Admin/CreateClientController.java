package com.example.school_db.Controllers.Admin;

import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class CreateClientController implements Initializable {
    public TextField fName_fld;
    public TextField lName_fld;
    public TextField studID_fld;
    public TextField programme_fld;
    public TextField level_fld;
    public TextField GPA_fld;
    public TextField email_fld;
    public TextField pNumber_fld;
    public TextField date_fld;
    public CheckBox status_box;
    public Button create_student_btn;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}

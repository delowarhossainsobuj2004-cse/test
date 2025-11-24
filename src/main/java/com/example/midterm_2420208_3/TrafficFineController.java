package com.example.midterm_2420208_3;

import javafx.event.ActionEvent;
import javafx.scene.control.*;

import java.sql.Array;
import java.util.ArrayList;

public class TrafficFineController
{
    @javafx.fxml.FXML
    private TextField vehicleRegNoTextField;
    @javafx.fxml.FXML
    private TableColumn<TrafficFine, Integer> amountCol;
    @javafx.fxml.FXML
    private TextField amountTextField;
    @javafx.fxml.FXML
    private TextField officerIdTextField;
    @javafx.fxml.FXML
    private TableColumn<TrafficFine, Integer> vehicleRegNoCol;
    @javafx.fxml.FXML
    private TableView<TrafficFine> tableView;
    @javafx.fxml.FXML
    private TableColumn<TrafficFine, Integer> issueDateCol;
    @javafx.fxml.FXML
    private ComboBox<String> fineTypeComboBox;
    @javafx.fxml.FXML
    private TableColumn<TrafficFine, String> fineTypeCol;
    @javafx.fxml.FXML
    private TableColumn<TrafficFine, Integer> officerIdCol;
    @javafx.fxml.FXML
    private DatePicker paymentDueDatePicker;
    @javafx.fxml.FXML
    private TableColumn<TrafficFine, Integer> fineIdCol;
    @javafx.fxml.FXML
    private TextField fineIdTextField;
    @javafx.fxml.FXML
    private Label showResultLabel;
    @javafx.fxml.FXML
    private DatePicker issueDatePicker;
    @javafx.fxml.FXML
    private TableColumn<TrafficFine, Integer> paymentDueDateCol;

    private ArrayList<new Control>
           Array = <new Array >();

    @javafx.fxml.FXML
    public void initialize() {
        fineTypeComboBox.getItems().addAll("OverSpeed", "IlligalParking", "DocumrntExpired", "NoLicense");

        int fineID= Integer.parseInt(fineIdTextField.getText());
        fineIdTextField.getText("Fine Id");
        amountTextField.getText("Amount");
        vehicleRegNoTextField.getText("Vehicle Reg No");
        issueDatePicker.getDayCellFactory("Issue Date");
        paymentDueDatePicker.getDayCellFactory("Payment Due Date");
        officerIdTextField.getText("Officer Id");





    }

    @javafx.fxml.FXML
    public void newTrafficFineButtonOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void tableViewContentButtonOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void tableViewWithFilteredRowsButtonOnAction(ActionEvent actionEvent) {
    }
}
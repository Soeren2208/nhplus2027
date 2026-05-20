package de.hitec.nhplus.controller;

import de.hitec.nhplus.datastorage.DaoFactory;
import de.hitec.nhplus.datastorage.TreatmentDao;
import javafx.beans.value.ChangeListener;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import de.hitec.nhplus.model.Patient;
import de.hitec.nhplus.model.Treatment;
import de.hitec.nhplus.utils.DateConverter;
import javafx.util.StringConverter;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.logging.Level;
import java.util.logging.Logger;

public class NewTreatmentController {

    private static final Logger LOGGER = Logger.getLogger(NewTreatmentController.class.getName());

    @FXML
    private Label labelFirstName;

    @FXML
    private Label labelSurname;

    @FXML
    private TextField textFieldBegin;

    @FXML
    private TextField textFieldEnd;

    @FXML
    private TextField textFieldDescription;

    @FXML
    private TextArea textAreaRemarks;

    @FXML
    private DatePicker datePicker;

    @FXML
    private Button buttonAdd;

    private AllTreatmentController controller;
    private Patient patient;
    private Stage stage;

    public void initialize(AllTreatmentController controller, Stage stage, Patient patient) {
        this.controller= controller;
        this.patient = patient;
        this.stage = stage;

        this.buttonAdd.setDisable(true);
        ChangeListener<String> inputNewPatientListener = (observableValue, oldText, newText) ->
                NewTreatmentController.this.buttonAdd.setDisable(!NewTreatmentController.this.areInputDataValid());
        this.textFieldBegin.textProperty().addListener((obs, oldText, newText) -> {
            if (!newText.isBlank()) {
                try {
                    DateConverter.convertStringToLocalTime(newText);
                    textFieldBegin.setStyle("");
                } catch (Exception exception) {
                    textFieldBegin.setStyle("-fx-border-color: red; -fx-border-width: 2;");
                }
            } else {
                textFieldBegin.setStyle("");
            }
            NewTreatmentController.this.buttonAdd.setDisable(!NewTreatmentController.this.areInputDataValid());
        });
        this.textFieldEnd.textProperty().addListener((obs, oldText, newText) -> {
            if (!newText.isBlank()) {
                try {
                    DateConverter.convertStringToLocalTime(newText);
                    textFieldEnd.setStyle("");
                } catch (Exception exception) {
                    textFieldEnd.setStyle("-fx-border-color: red; -fx-border-width: 2;");
                }
            } else {
                textFieldEnd.setStyle("");
            }
            NewTreatmentController.this.buttonAdd.setDisable(!NewTreatmentController.this.areInputDataValid());
        });
        this.textFieldDescription.textProperty().addListener(inputNewPatientListener);
        this.textAreaRemarks.textProperty().addListener(inputNewPatientListener);
        this.datePicker.getEditor().textProperty().addListener((obs, oldText, newText) -> {
            if (!newText.isBlank()) {
                try {
                    DateConverter.convertStringToLocalDate(newText);
                    datePicker.setStyle("");
                } catch (Exception exception) {
                    datePicker.setStyle("-fx-border-color: red; -fx-border-width: 2;");
                }
            } else {
                datePicker.setStyle("");
            }
            NewTreatmentController.this.buttonAdd.setDisable(!NewTreatmentController.this.areInputDataValid());
        });
        this.datePicker.valueProperty().addListener((observableValue, localDate, t1) -> {
            datePicker.setStyle("");
            NewTreatmentController.this.buttonAdd.setDisable(!NewTreatmentController.this.areInputDataValid());
        });
        this.datePicker.setConverter(new StringConverter<>() {
            @Override
            public String toString(LocalDate localDate) {
                return (localDate == null) ? "" : DateConverter.convertLocalDateToString(localDate);
            }

            @Override
            public LocalDate fromString(String localDate) {
                if (localDate == null || localDate.isBlank()) {
                    return null;
                }
                return DateConverter.convertStringToLocalDate(localDate);
            }
        });
        this.showPatientData();
    }

    private void showPatientData(){
        this.labelFirstName.setText(patient.getFirstName());
        this.labelSurname.setText(patient.getSurname());
    }

    @FXML
    public void handleAdd(){
        LocalDate date = this.datePicker.getValue();
        LocalTime begin = DateConverter.convertStringToLocalTime(textFieldBegin.getText());
        LocalTime end = DateConverter.convertStringToLocalTime(textFieldEnd.getText());
        String description = textFieldDescription.getText();
        String remarks = textAreaRemarks.getText();
        Treatment treatment = new Treatment(patient.getPid(), date, begin, end, description, remarks);
        createTreatment(treatment);
        controller.readAllAndShowInTableView();
        stage.close();
    }

    private void createTreatment(Treatment treatment) {
        TreatmentDao dao = DaoFactory.getDaoFactory().createTreatmentDao();
        try {
            dao.create(treatment);
        } catch (SQLException exception) {
            LOGGER.log(Level.SEVERE, "Fehler beim Anlegen der Behandlung", exception);
        }
    }

    @FXML
    public void handleCancel(){
        stage.close();
    }

    private boolean areInputDataValid() {
        if (this.textFieldBegin.getText() == null || this.textFieldEnd.getText() == null) {
            return false;
        }
        try {
            LocalTime begin = DateConverter.convertStringToLocalTime(this.textFieldBegin.getText());
            LocalTime end = DateConverter.convertStringToLocalTime(this.textFieldEnd.getText());
            if (!end.isAfter(begin)) {
                return false;
            }
        } catch (Exception exception) {
            return false;
        }
        return !this.textFieldDescription.getText().isBlank() && this.datePicker.getValue() != null;
    }
}
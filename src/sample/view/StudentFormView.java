package sample.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import sample.model.Student;

public class StudentFormView {
    private final Stage stage = new Stage();
    private final TextField idField = new TextField();
    private final TextField nameField = new TextField();
    private final TextField departmentField = new TextField();
    private final TextField levelField = new TextField();
    private final TextField gpaField = new TextField();
    private final Button saveButton = new Button();
    private final Button cancelButton = new Button("Cancel");

    public StudentFormView(Student student) {
        boolean edit = student != null;
        stage.setTitle(edit ? "Edit Student" : "Add Student");
        stage.initModality(Modality.APPLICATION_MODAL);
        Label title = new Label(edit ? "Edit Student" : "Add New Student");
        saveButton.setText(edit ? "Save Changes" : "Save Student");
        if (edit) { idField.setText(student.getId()); nameField.setText(student.getName()); departmentField.setText(student.getDepartment()); levelField.setText(String.valueOf(student.getLevel())); gpaField.setText(String.valueOf(student.getGpa())); idField.setDisable(true); }
        idField.setPromptText("Student ID"); nameField.setPromptText("Full name"); departmentField.setPromptText("Department"); levelField.setPromptText("1 - 4"); gpaField.setPromptText("0.0 - 4.0");
        GridPane form = new GridPane(); form.setHgap(14); form.setVgap(13);
        add(form, "Student ID", idField, 0); add(form, "Full Name", nameField, 1); add(form, "Department", departmentField, 2); add(form, "Level", levelField, 3); add(form, "GPA", gpaField, 4);
        HBox buttons = new HBox(10, saveButton, cancelButton); buttons.setAlignment(Pos.CENTER_RIGHT);
        VBox root = new VBox(18, title, form, buttons); root.setPadding(new Insets(25));
        stage.setScene(new Scene(root, 460, 360));
    }
    private void add(GridPane grid, String label, TextField field, int row) { grid.add(new Label(label), 0, row); grid.add(field, 1, row); field.setPrefWidth(280); }
    public Stage getStage() { return stage; }
    public TextField getIdField() { return idField; }
    public TextField getNameField() { return nameField; }
    public TextField getDepartmentField() { return departmentField; }
    public TextField getLevelField() { return levelField; }
    public TextField getGpaField() { return gpaField; }
    public Button getSaveButton() { return saveButton; }
    public Button getCancelButton() { return cancelButton; }
    public void show() { stage.showAndWait(); }
}

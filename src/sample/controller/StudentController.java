package sample.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;
import sample.model.Student;
import sample.service.StudentService;
import sample.view.StudentFormView;
import sample.view.StudentView;

public class StudentController {
    private final StudentView view = new StudentView();
    private final StudentService service = new StudentService();
    private final ObservableList<Student> allStudents = FXCollections.observableArrayList();

    public StudentController() {
        allStudents.addAll(service.loadStudents());
        view.getTable().setItems(allStudents);
        view.getSearchField().textProperty().addListener((obs, oldValue, newValue) -> filter(newValue));
        view.getAddButton().setOnAction(e -> openForm(null));
        view.getEditButton().setOnAction(e -> editSelected());
        updateStats();
    }

    private void filter(String text) {
        String search = text.toLowerCase().trim();
        if (search.isEmpty()) view.getTable().setItems(allStudents);
        else view.getTable().setItems(FXCollections.observableArrayList(allStudents.stream().filter(s -> (s.getId()+" "+s.getName()+" "+s.getDepartment()).toLowerCase().contains(search)).toList()));
    }

    private void openForm(Student oldStudent) {
        StudentFormView form = new StudentFormView(oldStudent);
        form.getSaveButton().setOnAction(e -> save(form, oldStudent));
        form.getCancelButton().setOnAction(e -> form.getStage().close());
        form.show();
    }

    private void save(StudentFormView form, Student oldStudent) {
        try {
            String id = form.getIdField().getText().trim();
            String name = form.getNameField().getText().trim();
            String department = form.getDepartmentField().getText().trim();
            int level = Integer.parseInt(form.getLevelField().getText().trim());
            double gpa = Double.parseDouble(form.getGpaField().getText().trim());
            if (id.isEmpty() || name.isEmpty() || department.isEmpty() || level < 1 || level > 4 || gpa < 0 || gpa > 4) throw new IllegalArgumentException();
            Student student = new Student(id, name, department, level, gpa);
            if (oldStudent == null) { if (allStudents.stream().anyMatch(s -> s.getId().equals(id))) { alert("Duplicate ID", "This student ID already exists."); return; } service.addStudent(student); allStudents.add(student); alert("Success", "Student added successfully."); }
            else { service.updateStudent(oldStudent, student); allStudents.set(allStudents.indexOf(oldStudent), student); alert("Success", "Student updated successfully."); }
            view.getTable().setItems(allStudents); updateStats(); form.getStage().close();
        } catch (IllegalArgumentException ex) { alert("Invalid Data", "Enter a valid ID, name, department, level (1-4), and GPA (0-4)."); }
    }

    private void editSelected() { Student selected = view.getTable().getSelectionModel().getSelectedItem(); if (selected == null) alert("No Student Selected", "Please select a student first."); else openForm(selected); }
    private void updateStats() { view.getTotalValue().setText(String.valueOf(allStudents.size())); view.getActiveValue().setText(String.valueOf(allStudents.stream().filter(s -> s.getGpa() >= 2.0).count())); view.getAtRiskValue().setText(String.valueOf(allStudents.stream().filter(s -> s.getGpa() < 2.0).count())); }
    private void alert(String title, String message) { Alert alert = new Alert(Alert.AlertType.INFORMATION); alert.setTitle(title); alert.setHeaderText(null); alert.setContentText(message); alert.showAndWait(); }
    public StudentView getView() { return view; }
}

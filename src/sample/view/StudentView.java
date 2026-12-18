package sample.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import sample.model.Student;

public class StudentView {
    private final BorderPane root = new BorderPane();
    private final TextField searchField = new TextField();
    private final TableView<Student> table = new TableView<>();
    private final Button addButton = menu("＋  Add Student");
    private final Button editButton = menu("✎  Edit Student");
    private final Label totalValue = new Label("0");
    private final Label activeValue = new Label("0");
    private final Label atRiskValue = new Label("0");

    public StudentView() { root.setTop(header()); root.setLeft(sidebar()); root.setCenter(content()); }
    private HBox header() { Label brand = new Label("FCI STUDENT CARE"); Label sub = new Label("College Student Management System"); VBox left = new VBox(3, brand, sub); Label user = new Label("Admin  • Online"); HBox h = new HBox(left, user); HBox.setHgrow(left, Priority.ALWAYS); h.setAlignment(Pos.CENTER_LEFT); h.setPadding(new Insets(15, 25, 15, 25)); return h; }
    private VBox sidebar() { VBox s = new VBox(10); s.setPadding(new Insets(20)); s.setPrefWidth(240); s.getChildren().addAll(new Label("DASHBOARD"), menu("⌂  Home"), menu("☷  Students"), menu("▣  Courses"), menu("▤  Reports"), new Label("MANAGEMENT"), addButton, editButton, menu("⚙  Settings")); Region spacer = new Region(); VBox.setVgrow(spacer, Priority.ALWAYS); s.getChildren().addAll(spacer, menu("⇥  Logout")); return s; }
    private static Button menu(String text) { Button b = new Button(text); b.setMaxWidth(Double.MAX_VALUE); b.setPrefHeight(42); b.setAlignment(Pos.CENTER_LEFT); return b; }
    private VBox content() { VBox c = new VBox(18); c.setPadding(new Insets(30)); Label title = new Label("Student Search"); Label desc = new Label("Search and manage students enrolled in the college"); VBox heading = new VBox(5, title, desc); searchField.setPromptText("Search by student ID, name or department..."); searchField.setPrefHeight(40); Button search = new Button("Search"); search.setPrefHeight(40); HBox searchBox = new HBox(10, searchField, search); HBox.setHgrow(searchField, Priority.ALWAYS); HBox stats = new HBox(15, card("Total Students", totalValue), card("Active Students", activeValue), card("At Risk", atRiskValue)); Label tableTitle = new Label("Registered Students"); createColumns(); c.getChildren().addAll(heading, searchBox, stats, tableTitle, table); VBox.setVgrow(table, Priority.ALWAYS); return c; }
    private VBox card(String title, Label value) { VBox box = new VBox(8, new Label(title), value); box.setPadding(new Insets(15)); box.setPrefWidth(210); return box; }
    private void createColumns() { TableColumn<Student,String> id = col("Student ID", "id"); TableColumn<Student,String> name = col("Name", "name"); TableColumn<Student,String> dept = col("Department", "department"); TableColumn<Student,Integer> level = col("Level", "level"); TableColumn<Student,Double> gpa = col("GPA", "gpa"); TableColumn<Student,String> status = col("Status", "status"); table.getColumns().addAll(id,name,dept,level,gpa,status); table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY); }
    private <T> TableColumn<Student,T> col(String title, String property) { TableColumn<Student,T> c = new TableColumn<>(title); c.setCellValueFactory(new PropertyValueFactory<>(property)); return c; }
    public BorderPane getRoot() { return root; } public TextField getSearchField() { return searchField; } public TableView<Student> getTable() { return table; } public Button getAddButton() { return addButton; } public Button getEditButton() { return editButton; } public Label getTotalValue() { return totalValue; } public Label getActiveValue() { return activeValue; } public Label getAtRiskValue() { return atRiskValue; }
}

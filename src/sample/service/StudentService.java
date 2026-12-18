package sample.service;

import sample.model.Student;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class StudentService {
    private final String filePath = "Data/students.txt";

    public List<Student> loadStudents() {
        List<Student> students = new ArrayList<>();
        File file = new File(filePath);
        if (!file.exists()) return students;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] p = line.split(",", -1);
                if (p.length == 5) students.add(new Student(p[0], p[1], p[2], Integer.parseInt(p[3]), Double.parseDouble(p[4])));
            }
        } catch (IOException | NumberFormatException ignored) { }
        return students;
    }

    public void addStudent(Student student) {
        ensureParent();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
            writer.write(toLine(student));
            writer.newLine();
        } catch (IOException e) { throw new IllegalStateException("Could not save student", e); }
    }

    public void updateStudent(Student oldStudent, Student updatedStudent) {
        List<Student> students = loadStudents();
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(oldStudent.getId())) { students.set(i, updatedStudent); break; }
        }
        saveAll(students);
    }

    private void saveAll(List<Student> students) {
        ensureParent();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (Student student : students) { writer.write(toLine(student)); writer.newLine(); }
        } catch (IOException e) { throw new IllegalStateException("Could not save students", e); }
    }

    private String toLine(Student s) { return String.join(",", s.getId(), s.getName(), s.getDepartment(), String.valueOf(s.getLevel()), String.valueOf(s.getGpa())); }
    private void ensureParent() { File parent = new File(filePath).getParentFile(); if (parent != null) parent.mkdirs(); }
}

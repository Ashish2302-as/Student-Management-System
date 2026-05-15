/**
 * @author Ashish Singh
 * Enhanced Student Management System with Subject-wise Marks
 */
package View;

import service.StudentService;
import model.Student;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.Map;

public class StudentGUI extends Frame {
    private StudentService service;

    // Student Info Section
    Label studentNameLabel, rollNoLabel;
    TextField studentNameField, rollNoField;

    // Subject Marks Section
    Label subjectLabel, subjectMarksLabel;
    TextField subjectField, subjectMarksField;

    // Display Area
    TextArea displayArea;

    // Buttons
    Button addStudentBtn, addMarksBtn, updateMarksBtn, removeSubjectBtn;
    Button deleteStudentBtn, searchBtn, displayAllBtn, clearBtn;

    Panel topPanel, middlePanel, bottomPanel, buttonPanel1, buttonPanel2;

    public StudentGUI(String title) {
        super(title);
        service = new StudentService();
        initializeGUI();
        addEventHandlers();
    }

    private void initializeGUI() {
        setLayout(new BorderLayout(10, 10));

        // ===== TOP PANEL: Student Information =====
        topPanel = new Panel(new GridLayout(2, 2, 5, 5));
        topPanel.setBackground(new Color(100, 150, 200));

        studentNameLabel = new Label("Student Name:");
        studentNameField = new TextField(20);

        rollNoLabel = new Label("Roll No:");
        rollNoField = new TextField(20);

        topPanel.add(studentNameLabel);
        topPanel.add(studentNameField);
        topPanel.add(rollNoLabel);
        topPanel.add(rollNoField);

        // ===== MIDDLE PANEL: Subject Marks =====
        middlePanel = new Panel(new GridLayout(2, 2, 5, 5));
        middlePanel.setBackground(new Color(150, 150, 200));

        subjectLabel = new Label("Subject Name:");
        subjectField = new TextField(20);

        subjectMarksLabel = new Label("Marks (0-100):");
        subjectMarksField = new TextField(20);

        middlePanel.add(subjectLabel);
        middlePanel.add(subjectField);
        middlePanel.add(subjectMarksLabel);
        middlePanel.add(subjectMarksField);

        // ===== BUTTON PANEL 1: Subject Operations =====
        buttonPanel1 = new Panel(new GridLayout(1, 4, 5, 5));
        buttonPanel1.setBackground(new Color(200, 220, 100));

        addMarksBtn = new Button("Add Subject Marks");
        updateMarksBtn = new Button("Update Subject Marks");
        removeSubjectBtn = new Button("Remove Subject");
        addStudentBtn = new Button("Add Student");

        buttonPanel1.add(addStudentBtn);
        buttonPanel1.add(addMarksBtn);
        buttonPanel1.add(updateMarksBtn);
        buttonPanel1.add(removeSubjectBtn);

        // ===== BUTTON PANEL 2: General Operations =====
        buttonPanel2 = new Panel(new GridLayout(1, 4, 5, 5));
        buttonPanel2.setBackground(new Color(200, 200, 100));

        deleteStudentBtn = new Button("Delete Student");
        searchBtn = new Button("Search Student");
        displayAllBtn = new Button("Display All");
        clearBtn = new Button("Clear");

        buttonPanel2.add(deleteStudentBtn);
        buttonPanel2.add(searchBtn);
        buttonPanel2.add(displayAllBtn);
        buttonPanel2.add(clearBtn);

        // ===== BOTTOM PANEL: Results Display =====
        bottomPanel = new Panel(new BorderLayout());
        bottomPanel.setBackground(new Color(240, 240, 240));

        Label resultLabel = new Label("Results and Student Information:");
        displayArea = new TextArea(12, 80);
        displayArea.setEditable(false);
        displayArea.setBackground(new Color(255, 255, 255));
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

        bottomPanel.add(resultLabel, BorderLayout.NORTH);
        bottomPanel.add(displayArea, BorderLayout.CENTER);

        // Add all panels to frame
        Panel centerPanel = new Panel(new BorderLayout(5, 5));
        centerPanel.add(topPanel, BorderLayout.NORTH);
        centerPanel.add(middlePanel, BorderLayout.CENTER);

        Panel buttonCenterPanel = new Panel(new BorderLayout(5, 5));
        buttonCenterPanel.add(buttonPanel1, BorderLayout.NORTH);
        buttonCenterPanel.add(buttonPanel2, BorderLayout.SOUTH);

        add(centerPanel, BorderLayout.NORTH);
        add(buttonCenterPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        // Window close handler
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    private void addEventHandlers() {
        addStudentBtn.addActionListener(e -> handleAddStudent());
        addMarksBtn.addActionListener(e -> handleAddMarks());
        updateMarksBtn.addActionListener(e -> handleUpdateMarks());
        removeSubjectBtn.addActionListener(e -> handleRemoveSubject());
        deleteStudentBtn.addActionListener(e -> handleDeleteStudent());
        searchBtn.addActionListener(e -> handleSearchStudent());
        displayAllBtn.addActionListener(e -> handleDisplayAll());
        clearBtn.addActionListener(e -> handleClear());
    }

    private void handleAddStudent() {
        try {
            String name = studentNameField.getText();
            int rollNo = Integer.parseInt(rollNoField.getText());

            String result = service.addStudent(name, rollNo);
            displayArea.setText(result);
            if (result.contains("successfully")) {
                studentNameField.setText("");
                rollNoField.setText("");
            }
        } catch (NumberFormatException ex) {
            displayArea.setText("Error: Please enter a valid Roll No");
        }
    }

    private void handleAddMarks() {
        try {
            int rollNo = Integer.parseInt(rollNoField.getText());
            String subject = subjectField.getText();
            int marks = Integer.parseInt(subjectMarksField.getText());

            String result = service.addSubjectMarks(rollNo, subject, marks);
            displayArea.setText(result);
            if (result.contains("successfully")) {
                subjectField.setText("");
                subjectMarksField.setText("");
            }
        } catch (NumberFormatException ex) {
            displayArea.setText("Error: Please enter valid Roll No and Marks");
        }
    }

    private void handleUpdateMarks() {
        try {
            int rollNo = Integer.parseInt(rollNoField.getText());
            String subject = subjectField.getText();
            int marks = Integer.parseInt(subjectMarksField.getText());

            String result = service.updateSubjectMarks(rollNo, subject, marks);
            displayArea.setText(result);
            if (result.contains("successfully")) {
                subjectField.setText("");
                subjectMarksField.setText("");
            }
        } catch (NumberFormatException ex) {
            displayArea.setText("Error: Please enter valid Roll No and Marks");
        }
    }

    private void handleRemoveSubject() {
        try {
            int rollNo = Integer.parseInt(rollNoField.getText());
            String subject = subjectField.getText();

            String result = service.removeSubject(rollNo, subject);
            displayArea.setText(result);
            subjectField.setText("");
        } catch (NumberFormatException ex) {
            displayArea.setText("Error: Please enter a valid Roll No");
        }
    }

    private void handleDeleteStudent() {
        try {
            int rollNo = Integer.parseInt(rollNoField.getText());
            String result = service.deleteStudent(rollNo);
            displayArea.setText(result);
            studentNameField.setText("");
            rollNoField.setText("");
        } catch (NumberFormatException ex) {
            displayArea.setText("Error: Please enter a valid Roll No");
        }
    }

    private void handleSearchStudent() {
        try {
            int rollNo = Integer.parseInt(rollNoField.getText());
            String result = service.searchStudent(rollNo);
            displayArea.setText(result);
        } catch (NumberFormatException ex) {
            displayArea.setText("Error: Please enter a valid Roll No");
        }
    }

    private void handleDisplayAll() {
        List<Student> students = service.getAllStudents();
        StringBuilder sb = new StringBuilder();
        sb.append("╔════════════════════════════════════════╗\n");
        sb.append("║         ALL STUDENTS' RECORDS          ║\n");
        sb.append("╚════════════════════════════════════════╝\n\n");

        if (students.isEmpty()) {
            sb.append("No students found in the system.");
        } else {
            for (int i = 0; i < students.size(); i++) {
                if (i > 0) sb.append("\n");
                sb.append(students.get(i).toString()).append("\n");
            }
        }
        displayArea.setText(sb.toString());
    }

    private void handleClear() {
        studentNameField.setText("");
        rollNoField.setText("");
        subjectField.setText("");
        subjectMarksField.setText("");
        displayArea.setText("");
        studentNameField.requestFocus();
    }

    public static void main(String[] args) {
        StudentGUI gui = new StudentGUI("Student Management System - Subject-wise Marks");
        gui.setVisible(true);
        gui.setSize(1000, 800);
        gui.setLocationRelativeTo(null);
    }
}


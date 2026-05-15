/**
 * @author Ashish Singh
 * Service layer for Student Management System
 */
package service;

import database.StudentDAO;
import model.Student;
import java.util.List;

public class StudentService {
    private StudentDAO dao;

    public StudentService() {
        this.dao = new StudentDAO();
    }

    // Add a new student with validation
    public String addStudent(String name, int rollNo) {
        if (name == null || name.trim().isEmpty()) {
            return "Error: Name cannot be empty";
        }
        if (rollNo <= 0) {
            return "Error: Roll number must be positive";
        }
        if (dao.studentExists(rollNo)) {
            return "Error: Student with this roll number already exists";
        }

        Student student = new Student();
        student.setName(name);
        student.setRollNo(rollNo);

        if (dao.addStudent(student)) {
            return "Student added successfully!";
        }
        return "Error: Could not add student";
    }

    // Add subject marks to a student
    public String addSubjectMarks(int rollNo, String subject, int marks) {
        if (subject == null || subject.trim().isEmpty()) {
            return "Error: Subject name cannot be empty";
        }
        if (marks < 0 || marks > 100) {
            return "Error: Marks must be between 0 and 100";
        }

        Student student = dao.getStudentByRollNo(rollNo);
        if (student == null) {
            return "Error: Student not found";
        }

        student.addSubjectMarks(subject, marks);
        dao.updateStudent(rollNo);
        return "Marks added for " + subject + " successfully!";
    }

    // Update subject marks
    public String updateSubjectMarks(int rollNo, String subject, int marks) {
        if (marks < 0 || marks > 100) {
            return "Error: Marks must be between 0 and 100";
        }

        Student student = dao.getStudentByRollNo(rollNo);
        if (student == null) {
            return "Error: Student not found";
        }

        if (!student.hasSubject(subject)) {
            return "Error: Subject not found for this student";
        }

        student.addSubjectMarks(subject, marks);
        dao.updateStudent(rollNo);
        return "Marks updated for " + subject + " successfully!";
    }

    // Remove subject
    public String removeSubject(int rollNo, String subject) {
        Student student = dao.getStudentByRollNo(rollNo);
        if (student == null) {
            return "Error: Student not found";
        }

        if (!student.hasSubject(subject)) {
            return "Error: Subject not found for this student";
        }

        student.removeSubject(subject);
        dao.updateStudent(rollNo);
        return "Subject removed successfully!";
    }

    // Get all students
    public List<Student> getAllStudents() {
        return dao.getAllStudents();
    }

    // Get student by roll number
    public Student getStudentByRollNo(int rollNo) {
        return dao.getStudentByRollNo(rollNo);
    }

    // Delete student
    public String deleteStudent(int rollNo) {
        if (dao.deleteStudent(rollNo)) {
            return "Student deleted successfully!";
        }
        return "Error: Student not found";
    }

    // Search student
    public String searchStudent(int rollNo) {
        Student student = dao.getStudentByRollNo(rollNo);
        if (student != null) {
            return student.toString();
        }
        return "Student not found";
    }
}

/**
 * @author Ashish Singh
 * Data Access Object for Student Management System
 */
package database;

import model.Student;
import java.io.*;
import java.util.*;

public class StudentDAO {
    private static final String FILE_PATH = "students.dat";
    private List<Student> students;

    public StudentDAO() {
        students = loadStudents();
    }

    // Load students from file
    @SuppressWarnings("unchecked")
    private List<Student> loadStudents() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_PATH))) {
            return (List<Student>) ois.readObject();
        } catch (FileNotFoundException e) {
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading students: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    // Save students to file
    private void saveStudents() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            oos.writeObject(students);
        } catch (IOException e) {
            System.err.println("Error saving students: " + e.getMessage());
        }
    }

    // Add a new student
    public boolean addStudent(Student student) {
        if (student == null) return false;
        students.add(student);
        saveStudents();
        return true;
    }

    // Get all students
    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    // Get student by roll number
    public Student getStudentByRollNo(int rollNo) {
        for (Student student : students) {
            if (student.getRollNo() == rollNo) {
                return student;
            }
        }
        return null;
    }

    // Update student
    public boolean updateStudent(int rollNo) {
        Student student = getStudentByRollNo(rollNo);
        if (student != null) {
            saveStudents();
            return true;
        }
        return false;
    }

    // Delete student by roll number
    public boolean deleteStudent(int rollNo) {
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getRollNo() == rollNo) {
                iterator.remove();
                saveStudents();
                return true;
            }
        }
        return false;
    }

    // Check if student exists
    public boolean studentExists(int rollNo) {
        return getStudentByRollNo(rollNo) != null;
    }
}

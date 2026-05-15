/**
 * @author Ashish Singh
 * Main Application Entry Point
 * Student Management System - Complete Version
 */

import View.StudentGUI;

public class Main {
    public static void main(String[] args) {
        StudentGUI gui = new StudentGUI("Student Management System");
        gui.setVisible(true);
        gui.setSize(800, 700);
        gui.setLocationRelativeTo(null);
    }
}

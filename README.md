# Student Management System - Subject-wise Marks Edition

A complete Java application for managing student records with subject-wise marks tracking and a modern GUI interface.

## Features

✅ **Add Students** - Create new student records with validation
✅ **Subject-wise Marks** - Add multiple subjects with individual marks for each student
✅ **Update Subject Marks** - Modify marks for existing subjects
✅ **Remove Subject** - Delete a subject from a student's record
✅ **Delete Students** - Remove complete student records
✅ **Search Students** - Find students by roll number with all their subject marks
✅ **Display All** - View all students with their subject-wise marks and averages
✅ **Calculate Statistics** - Automatic total marks and average calculation
✅ **Data Persistence** - Automatically saves data to file

## Project Structure

```
project1/
├── src/
│   ├── model/
│   │   └── Student.java              # Student model with subject-wise marks
│   ├── View/
│   │   └── StudentGUI.java           # Enhanced GUI with subject operations
│   ├── service/
│   │   └── StudentService.java       # Business logic layer
│   ├── database/
│   │   └── StudentDAO.java           # Data access/persistence layer
│   └── Main.java                     # Application entry point
└── project1.iml
```

## GUI Layout

The new GUI features multiple sections:

### 1. Student Information Section
- Student Name field
- Roll No field

### 2. Subject Marks Section
- Subject Name field
- Marks (0-100) field

### 3. Operations Buttons
**Student Operations:**
- Add Student
- Delete Student
- Search Student

**Subject Operations:**
- Add Subject Marks
- Update Subject Marks
- Remove Subject

**Utility:**
- Display All (shows all students with subject marks)
- Clear (clears all fields)

### 4. Results Display Area
- Shows operation results
- Displays student records with formatted subject-wise marks
- Shows total marks and average marks for each student

## How to Run

### Method 1: Using VS Code (Recommended)
1. Install Extension Pack for Java
2. Open the project
3. Click the "Run" button on `Main.java`

### Method 2: Using Terminal
```powershell
cd project1/src
javac Main.java
java Main
```

### Method 3: Command Line (Already Compiled)
```powershell
cd project1
java -cp out Main
```

## Usage Guide

### Adding a Student
1. Enter Student Name and Roll No
2. Click "Add Student"
3. Student is created with no subjects initially

### Adding Subject Marks
1. Enter Roll No of the student
2. Enter Subject Name
3. Enter Marks (0-100)
4. Click "Add Subject Marks"
5. Marks are added successfully

### Updating Subject Marks
1. Enter Roll No
2. Enter Subject Name (must exist)
3. Enter new Marks value
4. Click "Update Subject Marks"
5. Marks are updated

### Removing a Subject
1. Enter Roll No
2. Enter Subject Name to remove
3. Click "Remove Subject"
4. Subject is deleted from student's record

### Searching a Student
1. Enter Roll No
2. Click "Search Student"
3. Complete student profile with all subjects and marks displays

### Viewing All Students
1. Click "Display All"
2. All students display with:
   - Roll No and Name
   - All subjects with their marks
   - Total marks (sum of all subjects)
   - Average marks (mean of all subjects)

## Data Validation

- **Student Name**: Cannot be empty
- **Roll No**: Must be positive integer, must be unique
- **Subject Name**: Cannot be empty
- **Marks**: Must be between 0-100

## Automatic Calculations

The system automatically calculates:
- **Total Marks**: Sum of all subject marks
- **Average Marks**: Mean of all subject marks (displayed to 2 decimal places)

## Data Storage

Student records are automatically saved to `students.dat` file using Java serialization. Data persists between sessions.

## Example Workflow

```
1. Add Student:  John (Roll: 101)
2. Add Marks:    Math = 85
3. Add Marks:    English = 90
4. Add Marks:    Science = 88
5. Search:       Shows John with all 3 subjects and stats
6. Update Marks: Math = 92
7. Display All:  Shows all students with full details
```

## Author

Ashish Singh

## Version

2.0 - Subject-wise Marks Edition

## Date

May 15, 2026


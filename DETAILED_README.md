# 📚 Student Management System

A comprehensive **Java-based desktop application** for managing student academic records with subject-wise marks tracking, real-time calculations, and persistent data storage.

---

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Project Structure](#project-structure)
- [Technical Stack](#technical-stack)
- [Installation & Setup](#installation--setup)
- [How to Run](#how-to-run)
- [Usage Guide](#usage-guide)
- [Architecture](#architecture)
- [Data Storage](#data-storage)
- [Validation Rules](#validation-rules)
- [Screenshots](#screenshots)
- [Future Enhancements](#future-enhancements)
- [Author](#author)

---

## 📖 Overview

This project is designed for **educational institutions** to efficiently manage student records. It provides a user-friendly graphical interface for performing CRUD operations, tracking subject-wise marks, and automatically calculating performance statistics.

**Key Highlights:**
- ✅ Easy-to-use GUI with intuitive controls
- ✅ Subject-wise mark tracking with real-time calculations
- ✅ Automatic total and average mark computation
- ✅ Persistent file-based data storage
- ✅ Clean MVC architecture
- ✅ Comprehensive input validation

---

## ⭐ Features

### Core Features
- **Add Students**: Create new student records with unique roll numbers
- **Subject-wise Marks**: Track multiple subjects per student
- **Add/Update Marks**: Easily add new subjects or update existing marks
- **Remove Subjects**: Delete specific subjects from student records
- **Search Functionality**: Find students by roll number
- **View All**: Display complete list of all students with statistics
- **Delete Students**: Remove complete student records

### Advanced Features
- **Automatic Calculations**: Real-time total and average mark computation
- **Data Persistence**: Auto-save to file (survives app restart)
- **Input Validation**: Comprehensive validation for all inputs
- **Error Handling**: Clear error messages for invalid operations
- **Modern GUI**: Color-coded sections for better UX

---

## 📁 Project Structure

```
StudentManagementSystem/
├── project1/
│   ├── src/
│   │   ├── model/
│   │   │   └── Student.java              # Student entity with subject marks
│   │   ├── View/
│   │   │   └── StudentGUI.java           # GUI interface & event handlers
│   │   ├── service/
│   │   │   └── StudentService.java       # Business logic layer
│   │   ├── database/
│   │   │   └── StudentDAO.java           # Data persistence layer
│   │   └── Main.java                     # Application entry point
│   ├── out/                              # Compiled .class files
│   ├── students.dat                      # Serialized data storage
│   └── project1.iml                      # IntelliJ module config
├── .idea/                                # IntelliJ IDEA config
├── README.md                             # Project documentation
└── LICENSE                               # (Optional)
```

---

## 🛠️ Technical Stack

| Component | Technology |
|-----------|-----------|
| **Language** | Java 8+ |
| **GUI Framework** | AWT (Abstract Window Toolkit) |
| **Architecture Pattern** | MVC (Model-View-Controller) |
| **Data Storage** | Java Serialization (File-based) |
| **Build Tool** | javac (Native Java Compiler) |
| **IDE Support** | IntelliJ IDEA, VS Code, Eclipse |

---

## 💾 Installation & Setup

### Prerequisites
- **Java Development Kit (JDK) 8 or higher**
- **Any Java IDE** (IntelliJ IDEA, VS Code, Eclipse) or command line

### Step 1: Clone/Download Project
```bash
git clone <repository-url>
cd StudentManagementSystem/project1
```

### Step 2: Compile (Optional - Pre-compiled binaries included)
```bash
cd src
javac -d ../out model/Student.java database/StudentDAO.java service/StudentService.java View/StudentGUI.java Main.java
```

---

## 🚀 How to Run

### **Option 1: Using VS Code (Recommended)**
1. Install **Extension Pack for Java** extension
2. Open the project folder
3. Click **Run** button on `Main.java`

### **Option 2: Using IntelliJ IDEA**
1. Open project in IntelliJ
2. Navigate to `src/Main.java`
3. Right-click → **Run 'Main'**
4. Or press `Shift + F10`

### **Option 3: Using Terminal**
```powershell
cd project1
java -cp out Main
```

### **Option 4: Command Line (Fresh Compile)**
```bash
cd project1/src
javac -d ../out model/Student.java database/StudentDAO.java service/StudentService.java View/StudentGUI.java Main.java
cd ..
java -cp out Main
```

---

## 📖 Usage Guide

### **1. Adding a Student**
```
1. Enter Student Name in the Name field
2. Enter Roll No (unique identifier)
3. Click "Add Student"
4. Message confirms: "Student added successfully!"
```

### **2. Adding Subject Marks**
```
1. Enter Roll No of the student
2. Enter Subject Name (e.g., Math, English, Science)
3. Enter Marks (0-100)
4. Click "Add Subject Marks"
5. Marks are stored automatically
```

### **3. Updating Subject Marks**
```
1. Enter Roll No
2. Enter existing Subject Name
3. Enter new Marks value
4. Click "Update Subject Marks"
5. Marks are updated (replaces old value)
```

### **4. Removing a Subject**
```
1. Enter Roll No
2. Enter Subject Name to remove
3. Click "Remove Subject"
4. Subject is deleted from student's record
```

### **5. Searching for a Student**
```
1. Enter Roll No
2. Click "Search Student"
3. Complete profile displays:
   - Roll No & Name
   - All subjects with marks
   - Total marks
   - Average marks (to 2 decimals)
```

### **6. Viewing All Students**
```
1. Click "Display All"
2. All students display with complete details:
   - Roll No and Name
   - Subject-wise marks
   - Total marks (sum)
   - Average marks (mean)
```

### **7. Deleting a Student**
```
1. Enter Roll No
2. Click "Delete Student"
3. Complete student record is removed
```

### **8. Clearing Fields**
```
1. Click "Clear"
2. All input fields reset
3. Display area clears
```

---

## 🏗️ Architecture

### **MVC Pattern Implementation**

```
┌─────────────────────────────────────┐
│         PRESENTATION LAYER          │
│         StudentGUI (View)           │
│  - User Interface                   │
│  - Event Handling                   │
│  - Display Results                  │
└────────────────┬────────────────────┘
                 │ (calls)
┌────────────────▼────────────────────┐
│       BUSINESS LOGIC LAYER          │
│      StudentService (Service)       │
│  - Validation                       │
│  - Business Rules                   │
│  - Processing                       │
└────────────────┬────────────────────┘
                 │ (calls)
┌────────────────▼────────────────────┐
│      DATA ACCESS LAYER              │
│      StudentDAO (Data Access)       │
│  - File I/O Operations              │
│  - Serialization/Deserialization    │
│  - CRUD Operations                  │
└────────────────┬────────────────────┘
                 │
┌────────────────▼────────────────────┐
│       PERSISTENCE LAYER             │
│       students.dat (File)           │
│  - Binary Data Storage              │
└─────────────────────────────────────┘
```

### **Class Responsibilities**

| Class | Responsibility |
|-------|-----------------|
| **Student** | Data model with subject marks management |
| **StudentDAO** | File I/O and serialization |
| **StudentService** | Validation and business logic |
| **StudentGUI** | User interface and event handling |
| **Main** | Application entry point |

---

## 💾 Data Storage

### **Storage Mechanism: Java Serialization**

Data is stored using **Java Object Serialization** in a binary file:

```
students.dat (Binary Format)
├── ArrayList of Student objects
├── Each Student contains:
│   ├── name (String)
│   ├── rollNo (int)
│   └── subjectMarks (HashMap<String, Integer>)
```

### **Key Points**

- **Format**: Binary (not human-readable)
- **Location**: `project1/students.dat`
- **Auto-Save**: Saves automatically on every operation
- **Auto-Load**: Loads on application startup
- **Persistence**: Data survives application restart

### **File Operations**

```java
// Save to file
ObjectOutputStream oos = new ObjectOutputStream(
    new FileOutputStream("students.dat"));
oos.writeObject(studentList);

// Load from file
ObjectInputStream ois = new ObjectInputStream(
    new FileInputStream("students.dat"));
List<Student> students = (List<Student>) ois.readObject();
```

---

## ✅ Validation Rules

| Field | Rule | Example |
|-------|------|---------|
| **Student Name** | Cannot be empty | "John Doe" |
| **Roll No** | Must be positive, unique | 101, 102, 103 |
| **Subject Name** | Cannot be empty | "Math", "English" |
| **Marks** | 0-100, integer | 85, 90, 100 |
| **Duplicate Roll No** | Not allowed | Only one per student |

### **Error Messages**

```
"Error: Name cannot be empty"
"Error: Roll number must be positive"
"Error: Marks must be between 0 and 100"
"Error: Student with this roll number already exists"
"Error: Student not found"
"Error: Subject not found for this student"
```

---

## 📊 GUI Layout

```
┌────────────────────────────────────────────────┐
│  Student Management System - Subject-wise     │
├────────────────────────────────────────────────┤
│                                                │
│  Student Name: [________________]              │
│  Roll No: [________________]                   │
│                                                │
│  Subject Name: [________________]              │
│  Marks (0-100): [________________]             │
│                                                │
│  [Add Stud] [Add Marks] [Update] [Remove]     │
│  [Delete]   [Search]    [Display All] [Clear] │
│                                                │
│  ┌──────────────────────────────────────────┐ │
│  │ Results and Student Information:         │ │
│  │                                          │ │
│  │ Roll No: 101 | Name: John               │ │
│  │ Subject-wise Marks:                      │ │
│  │   Math: 85                               │ │
│  │   English: 90                            │ │
│  │ Total Marks: 175 | Average: 87.50       │ │
│  │                                          │ │
│  └──────────────────────────────────────────┘ │
└────────────────────────────────────────────────┘
```

---

## 🎯 Example Workflow

### **Scenario: Add a Student and Track Marks**

```
Step 1: Add Student
  Input:  Name = "Alice", Roll No = 101
  Action: Click "Add Student"
  Result: "Student added successfully!"

Step 2: Add Math Marks
  Input:  Roll No = 101, Subject = "Math", Marks = 92
  Action: Click "Add Subject Marks"
  Result: "Marks added for Math successfully!"

Step 3: Add English Marks
  Input:  Roll No = 101, Subject = "English", Marks = 88
  Action: Click "Add Subject Marks"
  Result: "Marks added for English successfully!"

Step 4: Add Science Marks
  Input:  Roll No = 101, Subject = "Science", Marks = 95
  Action: Click "Add Subject Marks"
  Result: "Marks added for Science successfully!"

Step 5: Search Student
  Input:  Roll No = 101
  Action: Click "Search Student"
  Result:
    Roll No: 101 | Name: Alice
    Subject-wise Marks:
      Math: 92
      English: 88
      Science: 95
    Total Marks: 275 | Average: 91.67

Step 6: Update Science Marks
  Input:  Roll No = 101, Subject = "Science", Marks = 98
  Action: Click "Update Subject Marks"
  Result: "Marks updated for Science successfully!"
```

---

## 🔮 Future Enhancements

- [ ] **Database Integration**: Replace file storage with MySQL/PostgreSQL
- [ ] **Reports Generation**: Export student records to PDF/Excel
- [ ] **GPA Calculation**: Implement grading system
- [ ] **User Authentication**: Login system with roles (Admin, Teacher)
- [ ] **Search & Filter**: Advanced search options
- [ ] **Batch Operations**: Import/Export student data
- [ ] **Swing/JavaFX GUI**: Modern UI framework
- [ ] **REST API**: Web service for remote access
- [ ] **Unit Tests**: JUnit test cases
- [ ] **Multi-threading**: Handle concurrent operations

---

## 📝 Example Output

### **Display All Students Output**

```
╔════════════════════════════════════════╗
║         ALL STUDENTS' RECORDS          ║
╚════════════════════════════════════════╝

Roll No: 101 | Name: John
Subject-wise Marks:
  Math: 85
  English: 90
Total Marks: 175 | Average: 87.50

Roll No: 102 | Name: Jane
Subject-wise Marks:
  Science: 88
  History: 92
Total Marks: 180 | Average: 90.00
```

---

## 🐛 Troubleshooting

| Issue | Solution |
|-------|----------|
| **Compilation Error** | Ensure all Java files are in correct folders |
| **"Class not found"** | Check `-cp` path includes all compiled classes |
| **GUI not appearing** | Ensure AWT libraries are available |
| **Data not persisting** | Check write permissions in project folder |
| **students.dat not found** | File creates automatically on first run |

---

## 📄 License

This project is open-source and available for educational purposes.

---

## 👤 Author

**Ashish Singh**  
Date: May 15, 2026  
Version: 2.0 - Subject-wise Marks Edition

---

## 🤝 Contributing

Feel free to fork this project and submit pull requests for improvements.

---

## 📞 Support

For issues or questions, please create an issue in the repository or contact the author.

---

**Happy Learning! 🎓**

package model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/** @author Ashish Singh */

public class Student implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private int rollNo;
    private Map<String, Integer> subjectMarks; // Subject -> Marks

    public Student() {
        this.subjectMarks = new HashMap<>();
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Subject-wise marks methods
    public void addSubjectMarks(String subject, int marks) {
        if (marks >= 0 && marks <= 100) {
            this.subjectMarks.put(subject, marks);
        }
    }

    public Integer getSubjectMarks(String subject) {
        return subjectMarks.get(subject);
    }

    public Map<String, Integer> getAllSubjectMarks() {
        return new HashMap<>(subjectMarks);
    }

    public void removeSubject(String subject) {
        subjectMarks.remove(subject);
    }

    public boolean hasSubject(String subject) {
        return subjectMarks.containsKey(subject);
    }

    public int getTotalMarks() {
        return subjectMarks.values().stream().mapToInt(Integer::intValue).sum();
    }

    public double getAverageMarks() {
        if (subjectMarks.isEmpty()) return 0;
        return (double) getTotalMarks() / subjectMarks.size();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Roll No: ").append(rollNo).append(" | Name: ").append(name).append("\n");
        sb.append("Subject-wise Marks:\n");
        for (Map.Entry<String, Integer> entry : subjectMarks.entrySet()) {
            sb.append("  ").append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }
        if (!subjectMarks.isEmpty()) {
            sb.append("Total Marks: ").append(getTotalMarks()).append(" | Average: ")
                    .append(String.format("%.2f", getAverageMarks()));
        }
        return sb.toString();
    }
}
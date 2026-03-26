/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author MAPESA
 */
public class Student {
    private int studentId;
    private String name;
    private int age;
    private String enrollmentNumber;
    

    public Student() {}

    public Student(int studentId, String name, int age, String enrollmentNumber) {
        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.enrollmentNumber = enrollmentNumber;
    }

    // Getters and setters
    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getEnrollmentNumber() { return enrollmentNumber; }
    public void setEnrollmentNumber(String enrollmentNumber) { this.enrollmentNumber = enrollmentNumber; }
}

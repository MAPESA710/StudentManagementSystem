/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author MAPESA
 */
import model.Enrollment;
import utils.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentDAO {
    
    // Assign a student to a course
    public boolean enrollStudent(int studentId, int courseId) {
        String sql = "INSERT INTO enrollments (student_id, course_id) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, studentId);
            stmt.setInt(2, courseId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false; // likely duplicate or foreign key violation
        }
    }

    // Remove an enrollment
    public boolean unenrollStudent(int enrollmentId) {
        String sql = "DELETE FROM enrollments WHERE enrollment_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, enrollmentId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get all enrollments with student name and course name (for display)
    // This returns a list of custom objects
    // For fetching a List<Object[]> where each array contains [enrollmentId, studentName, courseName].
    public List<Object[]> getAllEnrollmentsWithDetails() {
        List<Object[]> enrollments = new ArrayList<>();
        String sql = "SELECT e.enrollment_id, s.name AS student_name, c.course_name " +
                     "FROM enrollments e " +
                     "JOIN students s ON e.student_id = s.student_id " +
                     "JOIN courses c ON e.course_id = c.course_id";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                enrollments.add(new Object[]{
                    rs.getInt("enrollment_id"),
                    rs.getString("student_name"),
                    rs.getString("course_name")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return enrollments;
    }

    // Get all students (for dropdown)
    public List<Object[]> getAllStudentsForDropdown() {
        List<Object[]> students = new ArrayList<>();
        String sql = "SELECT student_id, name FROM students ORDER BY name";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                students.add(new Object[]{rs.getInt("student_id"), rs.getString("name")});
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }

    // Get all courses (for dropdown)
    public List<Object[]> getAllCoursesForDropdown() {
        List<Object[]> courses = new ArrayList<>();
        String sql = "SELECT course_id, course_name FROM courses ORDER BY course_name";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                courses.add(new Object[]{rs.getInt("course_id"), rs.getString("course_name")});
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return courses;
    }

    //To check if a student is already enrolled in a course
    public boolean isEnrolled(int studentId, int courseId) {
        String sql = "SELECT enrollment_id FROM enrollments WHERE student_id = ? AND course_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, studentId);
            stmt.setInt(2, courseId);
            ResultSet rs = stmt.executeQuery();
            return rs.next(); // returns true if exists
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}

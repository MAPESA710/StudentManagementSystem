/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author MAPESA
 */
import utils.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GradeDAO {
        // Get all enrollments with student name, course name, and current grade (if any)
    public List<Object[]> getAllEnrollmentsWithGrades() {
        List<Object[]> enrollments = new ArrayList<>();
        String sql = "SELECT e.enrollment_id, s.name AS student_name, c.course_name, g.grade " +
                     "FROM enrollments e " +
                     "JOIN students s ON e.student_id = s.student_id " +
                     "JOIN courses c ON e.course_id = c.course_id " +
                     "LEFT JOIN grades g ON e.enrollment_id = g.enrollment_id " +
                     "ORDER BY s.name, c.course_name";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                enrollments.add(new Object[]{
                    rs.getInt("enrollment_id"),
                    rs.getString("student_name"),
                    rs.getString("course_name"),
                    rs.getString("grade") // may be null
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return enrollments;
    }

    // Insert or update grade for a specific enrollment
    public boolean saveGrade(int enrollmentId, String grade) {
        // Check if grade already exists for this enrollment
        String checkSql = "SELECT grade_id FROM grades WHERE enrollment_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
            checkStmt.setInt(1, enrollmentId);
            ResultSet rs = checkStmt.executeQuery();
            if (rs.next()) {
                // Update existing
                int gradeId = rs.getInt("grade_id");
                String updateSql = "UPDATE grades SET grade = ? WHERE grade_id = ?";
                try (PreparedStatement updateStmt = conn.prepareStatement(updateSql)) {
                    updateStmt.setString(1, grade);
                    updateStmt.setInt(2, gradeId);
                    return updateStmt.executeUpdate() > 0;
                }
            } else {
                // Insert new
                String insertSql = "INSERT INTO grades (enrollment_id, grade) VALUES (?, ?)";
                try (PreparedStatement insertStmt = conn.prepareStatement(insertSql)) {
                    insertStmt.setInt(1, enrollmentId);
                    insertStmt.setString(2, grade);
                    return insertStmt.executeUpdate() > 0;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
// Get report for a specific student
public List<Object[]> getStudentGradeReport(int studentId) {

    List<Object[]> report = new ArrayList<>();

    String sql =
        "SELECT c.course_code, c.course_name, c.credits, g•grade " +
        "FROM enrollments e " +
        "JOIN courses c ON e.course_id = c.course_id " +
        "LEFT JOIN grades g ON e.enrollment_id = g.enrollment_id " +
        "WHERE e.student_id = ? " +
        "ORDER BY c.course_code";

    try (
        Connection conn = DBConnection.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)
    ) {

        stmt.setInt(1, studentId);

        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {

            report.add(
                new Object[] {
                    rs.getString("course_code"),
                    rs.getString("course_name"),
                    rs.getInt("credits"),
                    rs.getString("grade")
                }
            );
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return report;
}


// A method to get list of all students for dropdown
public List<Object[]> getAllStudentsForDropdown() {

    List<Object[]> students = new ArrayList<>();

    String sql =
        "SELECT student_id, name, enrollment_number FROM students " +
        "ORDER BY name";

    try (
        Connection conn = DBConnection.getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql)
    ) {

        while (rs.next()) {

            students.add(
                new Object[] {
                    rs.getInt("student_id"),
                    rs.getString("name"),
                    rs.getString("enrollment_number")
                }
            );
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return students;
}
// Get all courses and grades for a specific student
public List<Object[]> getStudentGrades(int studentId) {
    List<Object[]> results = new ArrayList<>();
    String sql = "SELECT c.course_code, c.course_name, c.credits, g.grade " +
                 "FROM enrollments e " +
                 "JOIN courses c ON e.course_id = c.course_id " +
                 "LEFT JOIN grades g ON e.enrollment_id = g.enrollment_id " +
                 "WHERE e.student_id = ? " +
                 "ORDER BY c.course_name";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setInt(1, studentId);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            results.add(new Object[]{
                rs.getString("course_code"),
                rs.getString("course_name"),
                rs.getInt("credits"),
                rs.getString("grade") != null ? rs.getString("grade") : "Not graded"
            });
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return results;
}

}

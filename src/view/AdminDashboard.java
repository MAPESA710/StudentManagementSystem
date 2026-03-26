/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;
import javax.swing.*;
import java.awt.*;

/**
 *
 * @author MAPESA
 */
public class AdminDashboard extends JFrame{

      public AdminDashboard() {
        setTitle("Admin Dashboard");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Create a tabbed pane
        JTabbedPane tabbedPane = new JTabbedPane();
        
        // Add StudentPanel as a tab
        StudentPanel studentPanel = new StudentPanel();
        tabbedPane.addTab("Students", studentPanel);
        
        // Course tab
        CoursePanel coursePanel = new CoursePanel();
        tabbedPane.addTab("Courses", coursePanel);
        
        //Enrollment tab
        EnrollmentPanel enrollmentPanel = new EnrollmentPanel();
        tabbedPane.addTab("Enrollments", enrollmentPanel);
        
        //Grades tab
        GradesPanel gradesPanel = new GradesPanel();
        tabbedPane.addTab("Grades", gradesPanel);
        
        //Report tab
        ReportPanel reportPanel = new ReportPanel();
        tabbedPane.addTab("Reports", reportPanel);
        
        // Optional: add logout button with layout
    JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    JButton logoutBtn = new JButton("Logout");
    logoutBtn.addActionListener(e -> {
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure?", "Logout", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
            new LoginFrame().setVisible(true);
        }
    });
    topPanel.add(logoutBtn);

    add(topPanel, BorderLayout.NORTH);
    add(tabbedPane, BorderLayout.CENTER);
        
       
        
        add(tabbedPane);
    }
    
}

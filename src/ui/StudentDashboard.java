package ui;

import javax.swing.*;
import model.Student;
import storage.AttendanceStorage;
import storage.ResultStorage;
import storage.FeeStorage;

import java.awt.*;

public class StudentDashboard extends JFrame {
    private JPanel panel;
    private JButton viewProfileBtn, viewAttendanceBtn, viewResultBtn, viewFeesBtn, logoutBtn;
    private final Student student;

    public StudentDashboard(Student s) {
        this.student = s;
        setTitle("Student Portal - " + s.name);
        setSize(420, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel(new GridLayout(2,3,8,8));
        viewProfileBtn = new JButton("View Profile");
        viewAttendanceBtn = new JButton("View Attendance");
        viewResultBtn = new JButton("View Result");
        viewFeesBtn = new JButton("View Fees");
        logoutBtn = new JButton("Logout");

        panel.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
        panel.add(viewProfileBtn);
        panel.add(viewAttendanceBtn);
        panel.add(viewResultBtn);
        panel.add(viewFeesBtn);
        panel.add(logoutBtn);

        add(panel);

        viewProfileBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                    "ID: " + student.id + "\nName: " + student.name + "\nClass: " + student.className);
        });
        viewAttendanceBtn.addActionListener(e -> new ViewAttendanceForm(student.id));
        viewResultBtn.addActionListener(e -> new ViewResultsForm(student.id));
        viewFeesBtn.addActionListener(e -> new ViewFeesForm(student.id));
        logoutBtn.addActionListener(e -> { new LoginForm(); dispose(); });

        setVisible(true);
    }
}

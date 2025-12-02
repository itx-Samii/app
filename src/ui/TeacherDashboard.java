package ui;

import javax.swing.*;
import model.Teacher;

import java.awt.*;

public class TeacherDashboard extends JFrame {
    private JPanel panel;
    private JButton addStudentBtn, viewStudentsBtn, markAttendanceBtn, addResultBtn, logoutBtn;
    private final Teacher teacher;

    public TeacherDashboard(Teacher teacher) {
        this.teacher = teacher;
        setTitle("Teacher Dashboard - " + teacher.name + " (Class: " + teacher.assignedClass + ")");
        setSize(480, 260);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel(new GridLayout(2,3,8,8));
        addStudentBtn = new JButton("Add Student");
        viewStudentsBtn = new JButton("View My Students");
        markAttendanceBtn = new JButton("Mark Attendance");
        addResultBtn = new JButton("Add Result");
        logoutBtn = new JButton("Logout");

        panel.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
        panel.add(addStudentBtn);
        panel.add(viewStudentsBtn);
        panel.add(markAttendanceBtn);
        panel.add(addResultBtn);
        panel.add(logoutBtn);

        add(panel);

        addStudentBtn.addActionListener(e -> new AddStudentForm(teacher.assignedClass));
        viewStudentsBtn.addActionListener(e -> new ViewStudentsForm(teacher.assignedClass));
        markAttendanceBtn.addActionListener(e -> new MarkAttendanceForm());
        addResultBtn.addActionListener(e -> new AddResultForm());
        logoutBtn.addActionListener(e -> { new LoginForm(); dispose(); });

        setVisible(true);
    }
}

package ui;

import javax.swing.*;
import java.awt.*;
import storage.StudentStorage;
import storage.TeacherStorage;
import storage.ParentStorage;
import storage.FeeStorage;
import storage.ResultStorage;
import storage.AttendanceStorage;
import storage.MessageStorage;
import model.Student;

public class AdminDashboard extends JFrame {
    private JPanel mainPanel;
    private JButton addTeacherBtn, addParentBtn, addStudentBtn, viewStudentsBtn,
            viewAttendanceBtn, addFeeBtn, addResultBtn, viewMessagesBtn, deleteStudentBtn, logoutBtn;

    public AdminDashboard() {
        setTitle("Admin Dashboard");
        setSize(520, 360);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        mainPanel = new JPanel(new GridLayout(5,2,8,8));
        addTeacherBtn = new JButton("Add Teacher");
        addParentBtn = new JButton("Register Parent");
        addStudentBtn = new JButton("Add Student");
        viewStudentsBtn = new JButton("View All Students");
        viewAttendanceBtn = new JButton("View Student Attendance");
        addFeeBtn = new JButton("Add Fee");
        addResultBtn = new JButton("Add Result");
        viewMessagesBtn = new JButton("View & Reply Complaints");
        deleteStudentBtn = new JButton("Delete Student");
        logoutBtn = new JButton("Logout");

        mainPanel.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
        mainPanel.add(addTeacherBtn);
        mainPanel.add(addParentBtn);
        mainPanel.add(addStudentBtn);
        mainPanel.add(viewStudentsBtn);
        mainPanel.add(viewAttendanceBtn);
        mainPanel.add(addFeeBtn);
        mainPanel.add(addResultBtn);
        mainPanel.add(viewMessagesBtn);
        mainPanel.add(deleteStudentBtn);
        mainPanel.add(logoutBtn);

        add(mainPanel);

        addTeacherBtn.addActionListener(e -> new AddTeacherForm());
        addParentBtn.addActionListener(e -> new AddParentForm());
        addStudentBtn.addActionListener(e -> new AddStudentForm());
        viewStudentsBtn.addActionListener(e -> new ViewStudentsForm());
        viewAttendanceBtn.addActionListener(e -> new ViewAttendanceForm());
        addFeeBtn.addActionListener(e -> new AddFeeForm());
        addResultBtn.addActionListener(e -> new AddResultForm());
        viewMessagesBtn.addActionListener(e -> new ViewMessagesForm(true));
        deleteStudentBtn.addActionListener(e -> new DeleteStudentForm());
        logoutBtn.addActionListener(e -> { new LoginForm(); dispose(); });

        setVisible(true);
    }
}

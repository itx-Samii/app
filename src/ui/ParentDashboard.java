package ui;

import javax.swing.*;
import storage.StudentStorage;
import model.Student;

import java.awt.*;

public class ParentDashboard extends JFrame {
    private JPanel panel;
    private JButton viewChildProfileBtn, viewAttendanceBtn, viewResultBtn, viewFeesBtn, sendComplaintBtn, inboxBtn, logoutBtn;
    private final int childId;

    public ParentDashboard(int childId) {
        this.childId = childId;
        Student s = StudentStorage.findById(childId);
        String childName = s == null ? "Unknown" : s.name;

        setTitle("Parent Portal - Child: " + childName);
        setSize(520, 240);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel(new GridLayout(2,4,8,8));
        viewChildProfileBtn = new JButton("View Child Profile");
        viewAttendanceBtn = new JButton("View Child Attendance");
        viewResultBtn = new JButton("View Child Result");
        viewFeesBtn = new JButton("View Child Fees");
        sendComplaintBtn = new JButton("Send Complaint");
        inboxBtn = new JButton("Inbox");
        logoutBtn = new JButton("Logout");

        panel.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
        panel.add(viewChildProfileBtn);
        panel.add(viewAttendanceBtn);
        panel.add(viewResultBtn);
        panel.add(viewFeesBtn);
        panel.add(sendComplaintBtn);
        panel.add(inboxBtn);
        panel.add(logoutBtn);

        add(panel);

        viewChildProfileBtn.addActionListener(e -> {
            Student st = StudentStorage.findById(childId);
            if (st != null) JOptionPane.showMessageDialog(this, "ID: " + st.id + "\nName: " + st.name + "\nClass: " + st.className);
            else JOptionPane.showMessageDialog(this, "Child not found.");
        });

        viewAttendanceBtn.addActionListener(e -> new ViewAttendanceForm(childId));
        viewResultBtn.addActionListener(e -> new ViewResultsForm(childId));
        viewFeesBtn.addActionListener(e -> new ViewFeesForm(childId));
        sendComplaintBtn.addActionListener(e -> new SendMessageForm("Parent of " + childId + " (ID: " + childId + ")"));
        inboxBtn.addActionListener(e -> new ViewMessagesForm(false, "Parent of " + childId + " (ID: " + childId + ")"));
        logoutBtn.addActionListener(e -> { new LoginForm(); dispose(); });

        setVisible(true);
    }
}

package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import storage.AttendanceStorage;
import model.Attendance;
import java.util.List;

public class ViewAttendanceForm extends JFrame {
    private JTable table;
    private JButton closeBtn;

    public ViewAttendanceForm() { this(-1); }

    public ViewAttendanceForm(int filterStudentId) {
        setTitle(filterStudentId <= 0 ? "Attendance Records" : "Attendance - Student " + filterStudentId);
        setSize(640, 360);
        setLocationRelativeTo(null);

        List<Attendance> list = AttendanceStorage.loadAll();
        String[] cols = {"StudentID","Date","Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        for (Attendance a : list) {
            if (filterStudentId <= 0 || a.studentID == filterStudentId)
                model.addRow(new Object[]{a.studentID, a.date, a.status});
        }
        table = new JTable(model);
        closeBtn = new JButton("Close");
        closeBtn.addActionListener(e -> dispose());
        add(new JScrollPane(table), "Center");
        add(closeBtn, "South");
        setVisible(true);
    }
}

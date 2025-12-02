package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import storage.StudentStorage;
import storage.AttendanceStorage;
import model.Student;
import model.Attendance;
import java.util.List;

public class MarkAttendanceForm extends JFrame {
    private JTable table;
    private JButton saveBtn, closeBtn;

    public MarkAttendanceForm() {
        setTitle("Mark Attendance");
        setSize(640,380);
        setLocationRelativeTo(null);

        List<Student> students = StudentStorage.loadAll();
        String[] cols = {"ID","Name","Status (P/A)"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        for (Student s : students) model.addRow(new Object[]{s.id, s.name, "P"});

        table = new JTable(model);
        saveBtn = new JButton("Save Attendance");
        closeBtn = new JButton("Close");

        saveBtn.addActionListener(e -> {
            try {
                for (int i=0; i<table.getRowCount(); i++) {
                    int id = Integer.parseInt(table.getValueAt(i,0).toString());
                    String status = table.getValueAt(i,2).toString().trim();
                    // Use today's date simple default format dd-MM-yyyy
                    String date = new java.text.SimpleDateFormat("dd-MM-yyyy").format(new java.util.Date());
                    AttendanceStorage.add(new Attendance(id, date, status));
                }
                JOptionPane.showMessageDialog(this, "Attendance saved.");
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error saving attendance: " + ex.getMessage()); }
        });

        closeBtn.addActionListener(e -> dispose());

        add(new JScrollPane(table), "Center");
        JPanel p = new JPanel(); p.add(saveBtn); p.add(closeBtn);
        add(p, "South");
        setVisible(true);
    }
}

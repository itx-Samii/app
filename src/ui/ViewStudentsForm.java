package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import storage.StudentStorage;
import model.Student;
import java.util.List;

public class ViewStudentsForm extends JFrame {
    private JTable table;
    private JButton closeBtn;

    public ViewStudentsForm() { this(""); }

    public ViewStudentsForm(String filterClass) {
        setTitle(filterClass.isEmpty() ? "All Students" : "Students - Class " + filterClass);
        setSize(640, 360);
        setLocationRelativeTo(null);

        List<Student> students = StudentStorage.loadAll();
        String[] cols = {"ID","Name","Class"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        for (Student s : students) {
            if (filterClass.isEmpty() || s.className.equals(filterClass))
                model.addRow(new Object[]{s.id, s.name, s.className});
        }
        table = new JTable(model);
        closeBtn = new JButton("Close");
        closeBtn.addActionListener(e -> dispose());

        add(new JScrollPane(table), "Center");
        add(closeBtn, "South");
        setVisible(true);
    }
}

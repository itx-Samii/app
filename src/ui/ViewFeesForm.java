package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import storage.FeeStorage;
import model.Fee;
import java.util.List;

public class ViewFeesForm extends JFrame {
    private JTable table;
    private JButton closeBtn;

    public ViewFeesForm() { this(-1); }

    public ViewFeesForm(int studentIdFilter) {
        setTitle(studentIdFilter <= 0 ? "Fees" : "Fees - Student " + studentIdFilter);
        setSize(640,360);
        setLocationRelativeTo(null);

        List<Fee> list = FeeStorage.loadAll();
        String[] cols = {"StudentID","Name","Class","Amount","Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        for (Fee f : list) {
            if (studentIdFilter <= 0 || f.studentID == studentIdFilter)
                model.addRow(new Object[]{f.studentID, f.name, f.className, f.amount, f.status});
        }
        table = new JTable(model);
        closeBtn = new JButton("Close");
        closeBtn.addActionListener(e -> dispose());
        add(new JScrollPane(table), "Center");
        add(closeBtn, "South");
        setVisible(true);
    }
}

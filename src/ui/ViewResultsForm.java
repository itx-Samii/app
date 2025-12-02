package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import storage.ResultStorage;
import model.Result;
import java.util.List;

public class ViewResultsForm extends JFrame {
    private JTable table;
    private JButton closeBtn;

    public ViewResultsForm() { this(-1); }

    public ViewResultsForm(int studentIdFilter) {
        setTitle(studentIdFilter <= 0 ? "Results" : "Results - Student " + studentIdFilter);
        setSize(640,360);
        setLocationRelativeTo(null);

        List<Result> list = ResultStorage.loadAll();
        String[] cols = {"StudentID","Name","Score","Total","Percentage","Grade"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        for (Result r : list) {
            if (studentIdFilter <= 0 || r.studentID == studentIdFilter)
                model.addRow(new Object[]{r.studentID, r.name, r.obtained, r.total, r.percentage, r.grade});
        }
        table = new JTable(model);
        closeBtn = new JButton("Close");
        closeBtn.addActionListener(e -> dispose());
        add(new JScrollPane(table), "Center");
        add(closeBtn, "South");
        setVisible(true);
    }
}

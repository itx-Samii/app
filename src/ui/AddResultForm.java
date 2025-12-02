package ui;

import javax.swing.*;
import storage.ResultStorage;
import storage.StudentStorage;
import model.Result;
import model.Student;

public class AddResultForm extends JFrame {
    private JPanel panel;
    private JTextField idField, totalField, obtainedField;
    private JButton saveBtn, cancelBtn;

    public AddResultForm() {
        setTitle("Add Result");
        setSize(340,220);
        setLocationRelativeTo(null);
        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        idField = new JTextField(); totalField = new JTextField(); obtainedField = new JTextField();
        saveBtn = new JButton("Save"); cancelBtn = new JButton("Cancel");

        panel.add(new JLabel("Student ID:")); panel.add(idField);
        panel.add(new JLabel("Total Marks:")); panel.add(totalField);
        panel.add(new JLabel("Obtained Marks:")); panel.add(obtainedField);
        panel.add(saveBtn); panel.add(cancelBtn);
        add(panel);

        saveBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                Student s = StudentStorage.findById(id);
                if (s == null) { JOptionPane.showMessageDialog(this, "Student not found"); return; }
                float total = Float.parseFloat(totalField.getText());
                float obtained = Float.parseFloat(obtainedField.getText());
                float percentage = (obtained / total) * 100f;
                char grade = (percentage >= 80) ? 'A' : (percentage >= 50) ? 'B' : 'F';
                ResultStorage.add(new Result(id, s.name, obtained, total, percentage, grade));
                JOptionPane.showMessageDialog(this, "Result added.");
                dispose();
            } catch (NumberFormatException ex) { JOptionPane.showMessageDialog(this, "Invalid number"); }
        });

        cancelBtn.addActionListener(e -> dispose());
        setVisible(true);
    }
}

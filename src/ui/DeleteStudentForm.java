package ui;

import javax.swing.*;
import storage.StudentStorage;
import storage.AttendanceStorage;
import storage.FeeStorage;
import storage.ResultStorage;
import storage.ParentStorage;

public class DeleteStudentForm extends JFrame {
    private JPanel panel;
    private JTextField idField;
    private JButton deleteBtn, cancelBtn;

    public DeleteStudentForm() {
        setTitle("Delete Student");
        setSize(320,150);
        setLocationRelativeTo(null);
        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        idField = new JTextField(); deleteBtn = new JButton("Delete"); cancelBtn = new JButton("Cancel");
        panel.add(new JLabel("Student ID to delete:")); panel.add(idField);
        panel.add(deleteBtn); panel.add(cancelBtn);
        add(panel);

        deleteBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText().trim());
                StudentStorage.deleteById(id);
                AttendanceStorage.deleteByStudentId(id);
                FeeStorage.deleteByStudentId(id);
                ResultStorage.deleteByStudentId(id);
                ParentStorage.deleteByChildId(id);
                JOptionPane.showMessageDialog(this, "Student and related records deleted.");
                dispose();
            } catch (NumberFormatException ex) { JOptionPane.showMessageDialog(this, "Invalid ID"); }
        });

        cancelBtn.addActionListener(e -> dispose());
        setVisible(true);
    }
}

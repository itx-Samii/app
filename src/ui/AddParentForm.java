package ui;

import javax.swing.*;
import storage.ParentStorage;
import storage.StudentStorage;
import model.Parent;
import model.Student;

public class AddParentForm extends JFrame {
    private JPanel panel;
    private JTextField childIdField;
    private JPasswordField passwordField;
    private JButton saveBtn, cancelBtn;

    public AddParentForm() {
        setTitle("Register Parent");
        setSize(320,200);
        setLocationRelativeTo(null);
        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        childIdField = new JTextField(); passwordField = new JPasswordField();
        saveBtn = new JButton("Create"); cancelBtn = new JButton("Cancel");

        panel.add(new JLabel("Child Student ID:")); panel.add(childIdField);
        panel.add(new JLabel("Parent Password:")); panel.add(passwordField);
        panel.add(saveBtn); panel.add(cancelBtn);
        add(panel);

        saveBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(childIdField.getText());
                Student s = StudentStorage.findById(id);
                if (s == null) { JOptionPane.showMessageDialog(this, "Student not found"); return; }
                String pass = new String(passwordField.getPassword());
                ParentStorage.add(new Parent(id, pass));
                JOptionPane.showMessageDialog(this, "Parent account created for " + s.name);
                dispose();
            } catch (NumberFormatException ex) { JOptionPane.showMessageDialog(this, "Invalid ID"); }
        });

        cancelBtn.addActionListener(e -> dispose());
        setVisible(true);
    }
}

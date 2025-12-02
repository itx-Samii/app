package ui;

import javax.swing.*;
import storage.TeacherStorage;
import model.Teacher;

public class AddTeacherForm extends JFrame {
    private JPanel panel;
    private JTextField idField, nameField, classField;
    private JPasswordField passwordField;
    private JButton saveBtn, cancelBtn;

    public AddTeacherForm() {
        setTitle("Add Teacher");
        setSize(360, 260);
        setLocationRelativeTo(null);

        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        idField = new JTextField();
        nameField = new JTextField();
        classField = new JTextField();
        passwordField = new JPasswordField();
        saveBtn = new JButton("Save");
        cancelBtn = new JButton("Cancel");

        panel.add(new JLabel("Teacher ID:")); panel.add(idField);
        panel.add(new JLabel("Name:")); panel.add(nameField);
        panel.add(new JLabel("Assigned Class:")); panel.add(classField);
        panel.add(new JLabel("Password:")); panel.add(passwordField);
        panel.add(saveBtn); panel.add(cancelBtn);

        add(panel);

        saveBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText().trim();
                String cls = classField.getText().trim();
                String pass = new String(passwordField.getPassword());

                if (name.isEmpty() || cls.isEmpty()) { JOptionPane.showMessageDialog(this, "Fill all fields"); return; }
                TeacherStorage.add(new Teacher(id, name, pass, cls));
                JOptionPane.showMessageDialog(this, "Teacher added.");
                dispose();
            } catch (NumberFormatException ex) { JOptionPane.showMessageDialog(this, "Invalid ID"); }
        });

        cancelBtn.addActionListener(e -> dispose());
        setVisible(true);
    }
}

package ui;

import javax.swing.*;
import model.Student;
import storage.StudentStorage;

public class AddStudentForm extends JFrame {
    private JPanel panel;
    private JTextField idField, nameField, classField, passwordField;
    private JButton saveBtn, cancelBtn;

    public AddStudentForm() { this(""); }

    public AddStudentForm(String fixedClass) {
        setTitle("Add Student");
        setSize(380, 260);
        setLocationRelativeTo(null);

        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        idField = new JTextField();
        nameField = new JTextField();
        classField = new JTextField();
        passwordField = new JTextField();
        saveBtn = new JButton("Save");
        cancelBtn = new JButton("Cancel");

        panel.add(new JLabel("Student ID:")); panel.add(idField);
        panel.add(new JLabel("Name:")); panel.add(nameField);
        panel.add(new JLabel("Class:")); panel.add(classField);
        panel.add(new JLabel("Password:")); panel.add(passwordField);
        panel.add(saveBtn); panel.add(cancelBtn);

        if (!fixedClass.isEmpty()) { classField.setText(fixedClass); classField.setEditable(false); }

        add(panel);

        saveBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText().trim();
                String cls = classField.getText().trim();
                String pass = passwordField.getText().trim();
                if (name.isEmpty() || cls.isEmpty()) { JOptionPane.showMessageDialog(this, "Fill all fields"); return; }
                Student s = new Student(id, name, cls, pass.isEmpty() ? id + "123" : pass);
                StudentStorage.add(s);
                JOptionPane.showMessageDialog(this, "Student saved to backend file.");
                dispose();
            } catch (NumberFormatException ex) { JOptionPane.showMessageDialog(this, "Invalid ID"); }
        });

        cancelBtn.addActionListener(e -> dispose());
        setVisible(true);
    }
}

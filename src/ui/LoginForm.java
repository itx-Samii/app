package ui;

import javax.swing.*;
import java.awt.*;
import storage.StudentStorage;
import model.Student;
import storage.TeacherStorage;
import model.Teacher;
import storage.ParentStorage;

public class LoginForm extends JFrame {
    private JPanel mainPanel;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JComboBox<String> roleBox;

    public LoginForm() {
        setTitle("School System - Login");
        setSize(360, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        roleBox = new JComboBox<>(new String[]{"Admin", "Teacher", "Student", "Parent"});
        usernameField = new JTextField(15);
        passwordField = new JPasswordField(15);
        loginButton = new JButton("Login");

        c.insets = new Insets(6,6,6,6);
        c.gridx = 0; c.gridy = 0; mainPanel.add(new JLabel("Role:"), c);
        c.gridx = 1; mainPanel.add(roleBox, c);

        c.gridx = 0; c.gridy = 1; mainPanel.add(new JLabel("Username/ID:"), c);
        c.gridx = 1; mainPanel.add(usernameField, c);

        c.gridx = 0; c.gridy = 2; mainPanel.add(new JLabel("Password:"), c);
        c.gridx = 1; mainPanel.add(passwordField, c);

        c.gridx = 1; c.gridy = 3; mainPanel.add(loginButton, c);

        add(mainPanel);

        loginButton.addActionListener(e -> {
            String role = (String) roleBox.getSelectedItem();
            String user = usernameField.getText().trim();
            String pass = new String(passwordField.getPassword());

            switch (role) {
                case "Admin":
                    if (user.equals("admin") && pass.equals("admin123")) {
                        new AdminDashboard();
                        dispose();
                    } else JOptionPane.showMessageDialog(this, "Invalid admin credentials");
                    break;
                case "Teacher":
                    try {
                        int id = Integer.parseInt(user);
                        Teacher t = TeacherStorage.findById(id);
                        if (t != null && t.password.equals(pass)) {
                            new TeacherDashboard(t);
                            dispose();
                        } else JOptionPane.showMessageDialog(this, "Invalid teacher credentials");
                    } catch (NumberFormatException ex) { JOptionPane.showMessageDialog(this, "Enter numeric ID"); }
                    break;
                case "Student":
                    try {
                        int id = Integer.parseInt(user);
                        Student s = StudentStorage.findById(id);
                        if (s != null && s.password.equals(pass)) {
                            new StudentDashboard(s);
                            dispose();
                        } else JOptionPane.showMessageDialog(this, "Invalid student credentials");
                    } catch (NumberFormatException ex) { JOptionPane.showMessageDialog(this, "Enter numeric ID"); }
                    break;
                case "Parent":
                    try {
                        int id = Integer.parseInt(user);
                        var p = ParentStorage.findByChildId(id);
                        if (p != null && p.password.equals(pass)) {
                            new ParentDashboard(id);
                            dispose();
                        } else JOptionPane.showMessageDialog(this, "Invalid parent credentials");
                    } catch (NumberFormatException ex) { JOptionPane.showMessageDialog(this, "Enter numeric ID"); }
                    break;
            }
        });

        setVisible(true);
    }
}

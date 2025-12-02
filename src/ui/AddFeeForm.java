package ui;

import javax.swing.*;
import storage.FeeStorage;
import storage.StudentStorage;
import model.Fee;
import model.Student;

public class AddFeeForm extends JFrame {
    private JPanel panel;
    private JTextField idField, amountField;
    private JComboBox<String> statusBox;
    private JButton saveBtn, cancelBtn;

    public AddFeeForm() {
        setTitle("Add Fee Record");
        setSize(340,200);
        setLocationRelativeTo(null);

        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        idField = new JTextField();
        amountField = new JTextField();
        statusBox = new JComboBox<>(new String[]{"Paid","Unpaid"});
        saveBtn = new JButton("Save"); cancelBtn = new JButton("Cancel");

        panel.add(new JLabel("Student ID:")); panel.add(idField);
        panel.add(new JLabel("Amount:")); panel.add(amountField);
        panel.add(new JLabel("Status:")); panel.add(statusBox);
        panel.add(saveBtn); panel.add(cancelBtn);
        add(panel);

        saveBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                Student s = StudentStorage.findById(id);
                if (s == null) { JOptionPane.showMessageDialog(this, "Student not found"); return; }
                float amount = Float.parseFloat(amountField.getText());
                FeeStorage.add(new Fee(id, s.name, s.className, amount, (String) statusBox.getSelectedItem()));
                JOptionPane.showMessageDialog(this, "Fee added.");
                dispose();
            } catch (NumberFormatException ex) { JOptionPane.showMessageDialog(this, "Invalid number"); }
        });

        cancelBtn.addActionListener(e -> dispose());
        setVisible(true);
    }
}

package ui;

import javax.swing.*;
import storage.MessageStorage;
import model.Message;

public class SendMessageForm extends JFrame {
    private JPanel panel;
    private JTextArea messageArea;
    private JButton sendBtn, cancelBtn;
    private final String sender;

    public SendMessageForm(String sender) {
        this.sender = sender;
        setTitle("Send Complaint / Message");
        setSize(420,260);
        setLocationRelativeTo(null);
        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        messageArea = new JTextArea(8, 30);
        sendBtn = new JButton("Send");
        cancelBtn = new JButton("Cancel");
        panel.add(new JLabel("From: " + sender));
        panel.add(new JScrollPane(messageArea));
        JPanel b = new JPanel(); b.add(sendBtn); b.add(cancelBtn);
        panel.add(b);
        add(panel);

        sendBtn.addActionListener(e -> {
            String content = messageArea.getText().trim();
            if (content.isEmpty()) { JOptionPane.showMessageDialog(this, "Write a message"); return; }
            MessageStorage.add(new Message(sender, content, "Pending"));
            JOptionPane.showMessageDialog(this, "Message sent.");
            dispose();
        });

        cancelBtn.addActionListener(e -> dispose());
        setVisible(true);
    }
}

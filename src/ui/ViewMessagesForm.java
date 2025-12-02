package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import storage.MessageStorage;
import model.Message;
import java.util.List;

public class ViewMessagesForm extends JFrame {
    // isAdmin true -> show reply UI; otherwise show parent-specific messages
    public ViewMessagesForm(boolean isAdmin) { this(isAdmin, null); }
    public ViewMessagesForm(boolean isAdmin, String filterSender) {
        setTitle(isAdmin ? "All Complaints (Admin)" : "My Complaints");
        setSize(720,360);
        setLocationRelativeTo(null);

        List<Message> list = MessageStorage.loadAll();
        String[] cols = isAdmin ? new String[]{"#", "Sender", "Message", "Reply"} : new String[]{"Message","Reply"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);

        int idx = 1;
        for (Message m : list) {
            if (filterSender != null && !m.sender.equals(filterSender)) continue;
            if (isAdmin) model.addRow(new Object[]{idx++, m.sender, m.content, m.reply});
            else model.addRow(new Object[]{m.content, m.reply});
        }

        JTable table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        add(sp, "Center");

        JPanel bottom = new JPanel();
        JButton close = new JButton("Close");
        bottom.add(close);

        if (isAdmin) {
            JButton replyBtn = new JButton("Reply Selected");
            bottom.add(replyBtn);
            replyBtn.addActionListener(e -> {
                int sel = table.getSelectedRow();
                if (sel < 0) { JOptionPane.showMessageDialog(this, "Select a row"); return; }
                int msgIndex = Integer.parseInt(table.getValueAt(sel, 0).toString()) - 1;
                String reply = JOptionPane.showInputDialog(this, "Enter reply:");
                if (reply != null) {
                    List<Message> all = MessageStorage.loadAll();
                    if (msgIndex >= 0 && msgIndex < all.size()) {
                        all.get(msgIndex).reply = reply;
                        MessageStorage.saveAll(all);
                        JOptionPane.showMessageDialog(this, "Reply saved.");
                        dispose();
                        new ViewMessagesForm(true);
                    } else JOptionPane.showMessageDialog(this, "Invalid selection");
                }
            });
        }

        add(bottom, "South");
        close.addActionListener(e -> dispose());
        setVisible(true);
    }

    // helper for non-admin shortcut
    public ViewMessagesForm() { this(false, null); }
}

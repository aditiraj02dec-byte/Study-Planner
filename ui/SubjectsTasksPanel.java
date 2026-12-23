package ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class SubjectsTasksPanel extends JPanel {

    private final DefaultTableModel tableModel;
    private final JTable table;
    private final JTextField subjectField;
    private final JTextField taskField;
    private final JTextField deadlineField;
    private final JComboBox<String> priorityBox;

    public SubjectsTasksPanel() {
        setLayout(new BorderLayout(10, 10));

        String[] columns = {"Subject", "Task", "Deadline (YYYY-MM-DD)", "Priority"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel formPanel = new JPanel(new GridLayout(2, 4, 8, 8));
        subjectField = new JTextField();
        taskField = new JTextField();
        deadlineField = new JTextField("2026-12-30");
        priorityBox = new JComboBox<>(new String[]{"Low", "Medium", "High"});

        formPanel.add(new JLabel("Subject"));
        formPanel.add(new JLabel("Task"));
        formPanel.add(new JLabel("Deadline"));
        formPanel.add(new JLabel("Priority"));
        formPanel.add(subjectField);
        formPanel.add(taskField);
        formPanel.add(deadlineField);
        formPanel.add(priorityBox);

        JButton addBtn = new JButton("Add");
        JButton editBtn = new JButton("Edit Selected");
        JButton deleteBtn = new JButton("Delete Selected");

        addBtn.addActionListener(e -> addTask());
        editBtn.addActionListener(e -> editTask());
        deleteBtn.addActionListener(e -> deleteTask());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedRowIntoForm();
            }
        });

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(addBtn);
        buttonPanel.add(editBtn);
        buttonPanel.add(deleteBtn);

        JPanel bottomContainer = new JPanel(new BorderLayout(6, 6));
        bottomContainer.add(formPanel, BorderLayout.CENTER);
        bottomContainer.add(buttonPanel, BorderLayout.SOUTH);

        add(bottomContainer, BorderLayout.SOUTH);
    }

    private boolean validateForm(String subject, String task, String deadline) {
        if (subject.isEmpty() || task.isEmpty() || deadline.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Subject, Task, aur Deadline bharna zaroori hai.", "Missing Input", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        try {
            LocalDate.parse(deadline);
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Deadline format YYYY-MM-DD hona chahiye (e.g. 2026-12-30).", "Invalid Date", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private void addTask() {
        String subject = subjectField.getText().trim();
        String task = taskField.getText().trim();
        String deadline = deadlineField.getText().trim();
        String priority = (String) priorityBox.getSelectedItem();

        if (!validateForm(subject, task, deadline)) {
            return;
        }

        // TODO: Member 1 ke PlannerService se task save karwaao
        tableModel.addRow(new Object[]{subject, task, deadline, priority});
        clearForm();
    }

    private void editTask() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Edit karne ke liye pehle ek row select karo.", "No Selection", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String subject = subjectField.getText().trim();
        String task = taskField.getText().trim();
        String deadline = deadlineField.getText().trim();
        String priority = (String) priorityBox.getSelectedItem();

        if (!validateForm(subject, task, deadline)) {
            return;
        }

        // TODO: Member 1 ke PlannerService mein update call karo
        tableModel.setValueAt(subject, row, 0);
        tableModel.setValueAt(task, row, 1);
        tableModel.setValueAt(deadline, row, 2);
        tableModel.setValueAt(priority, row, 3);
        clearForm();
    }

    private void deleteTask() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Delete karne ke liye pehle ek row select karo.", "No Selection", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Kya aap is task ko delete karna chahte ho?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            // TODO: Member 1 ke PlannerService se delete call karo
            tableModel.removeRow(row);
            clearForm();
        }
    }

    private void loadSelectedRowIntoForm() {
        int row = table.getSelectedRow();
        if (row == -1) {
            return;
        }
        subjectField.setText(String.valueOf(tableModel.getValueAt(row, 0)));
        taskField.setText(String.valueOf(tableModel.getValueAt(row, 1)));
        deadlineField.setText(String.valueOf(tableModel.getValueAt(row, 2)));
        priorityBox.setSelectedItem(String.valueOf(tableModel.getValueAt(row, 3)));
    }

    private void clearForm() {
        subjectField.setText("");
        taskField.setText("");
        table.clearSelection();
    }
}
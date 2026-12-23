package ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.DefaultTableModel;

public class TodayPlanPanel extends JPanel {

    private final DefaultTableModel planModel;
    private final JSpinner maxHoursSpinner;
    private final JLabel statusBanner;

    public TodayPlanPanel() {
        setLayout(new BorderLayout(10, 10));

        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        maxHoursSpinner = new JSpinner(new SpinnerNumberModel(4, 1, 16, 1));
        JButton generateBtn = new JButton("Generate Plan");
        JButton demoBtn = new JButton("Load Demo Semester");

        topBar.add(new JLabel("Daily Hour Cap:"));
        topBar.add(maxHoursSpinner);
        topBar.add(generateBtn);
        topBar.add(demoBtn);

        statusBanner = new JLabel("Status: Ready | Streak: 0 days");
        topBar.add(statusBanner);

        add(topBar, BorderLayout.NORTH);

        String[] cols = {"Subject", "Task", "Allocated Hours", "Reason"};
        planModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        add(new JScrollPane(new JTable(planModel)), BorderLayout.CENTER);

        generateBtn.addActionListener(e -> generatePlan());
        demoBtn.addActionListener(e -> loadDemoData());
    }

    private void generatePlan() {
        int cap = (Integer) maxHoursSpinner.getValue();
        planModel.setRowCount(0);

        // TODO: Member 1 ke PlannerService.generateDailyPlan(cap) se rows bharo
        planModel.addRow(new Object[]{"OS", "Deadlocks Notes", "2.0h", "Exam soon"});
        planModel.addRow(new Object[]{"DBMS", "SQL Joins Practice", "2.0h", "High priority"});

        if (cap > 6) {
            statusBanner.setText("Warning: Overload (> 6h/day) | Streak: 3 days");
            JOptionPane.showMessageDialog(this, "6 hours se zyada plan overload ho sakta hai.", "Overload Warning", JOptionPane.WARNING_MESSAGE);
        } else {
            statusBanner.setText("Plan Ready (" + cap + "h cap) | Streak: 3 days");
        }
    }

    private void loadDemoData() {
        planModel.setRowCount(0);
        // TODO: Member 1 ke demo dataset loader se connect karo
        planModel.addRow(new Object[]{"Java", "Swing Layouts", "1.5h", "Demo task"});
        planModel.addRow(new Object[]{"CN", "TCP vs UDP", "1.5h", "Demo task"});
        statusBanner.setText("Demo semester loaded | Streak: 5 days");
    }
}
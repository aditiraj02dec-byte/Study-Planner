package ui;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("Smart Study Planner & Academic Performance Tracker");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Subjects & Tasks", createPlaceholderPanel("Subjects & Tasks Tab (Step 2)"));
        tabs.addTab("Today's Plan", createPlaceholderPanel("Today's Plan Tab (Step 3)"));
        tabs.addTab("Syllabus & Marks", createPlaceholderPanel("Syllabus & Marks Tab (Step 4)"));
        tabs.addTab("Reports", createPlaceholderPanel("Reports & Export Tab (Step 5)"));

        add(tabs, BorderLayout.CENTER);
    }

    private JPanel createPlaceholderPanel(String text) {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        panel.add(label, BorderLayout.CENTER);
        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
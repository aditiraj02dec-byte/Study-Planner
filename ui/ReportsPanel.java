package ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class ReportsPanel extends JPanel {

    private final JTextArea previewArea;

    public ReportsPanel() {
        setLayout(new BorderLayout(10, 10));

        previewArea = new JTextArea();
        previewArea.setEditable(false);
        previewArea.setText("Click 'Load Existing CSV' or 'Generate Summary' to preview report.");
        add(new JScrollPane(previewArea), BorderLayout.CENTER);

        JButton loadBtn = new JButton("Load Existing CSV");
        JButton summaryBtn = new JButton("Generate Summary");
        JButton exportBtn = new JButton("Export Report...");

        loadBtn.addActionListener(e -> loadExistingCsv());
        summaryBtn.addActionListener(e -> generateSummary());
        exportBtn.addActionListener(e -> exportReport());

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        actions.add(loadBtn);
        actions.add(summaryBtn);
        actions.add(exportBtn);
        add(actions, BorderLayout.SOUTH);
    }

    private void loadExistingCsv() {
        File csv = new File("reports/progress_report.csv");
        if (!csv.exists()) {
            JOptionPane.showMessageDialog(this, "reports/progress_report.csv nahi mila.", "Not Found", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        try {
            previewArea.setText(Files.readString(csv.toPath(), StandardCharsets.UTF_8));
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "CSV padhne mein error: " + ex.getMessage(), "Read Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void generateSummary() {
        // TODO: Member 2 ke ReportFormatter se formatted summary lo
        previewArea.setText("Academic Progress Report\n------------------------\nStatus: Ready for integration with AnalyticsService.");
    }

    private void exportReport() {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File("progress_report_export.txt"));
        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                Files.writeString(chooser.getSelectedFile().toPath(), previewArea.getText(), StandardCharsets.UTF_8);
                JOptionPane.showMessageDialog(this, "Report export ho gayi.", "Exported", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Export fail: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
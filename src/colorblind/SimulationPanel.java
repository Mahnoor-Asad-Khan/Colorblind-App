// FILE: SimulationPanel.java
package colorblind;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

/**
 * Main simulation panel for loading and processing images with colorblind filters.
 */
public class SimulationPanel extends JPanel {
    private BufferedImage originalImage;
    private BufferedImage simulatedImage;
    private ImagePanel originalPanel;
    private ImagePanel simulatedPanel;
    private JComboBox<ColorVisionDeficiency> deficiencyComboBox;
    private JButton loadButton;
    private JButton processButton;
    private JButton analyzeButton;
    private JTextArea analysisArea;
    private JLabel statusLabel;

    public SimulationPanel() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        initComponents();
    }

    private void initComponents() {
        // Top control panel
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        controlPanel.setBackground(new Color(70, 130, 180));

        JLabel titleLabel = new JLabel("Image Simulation & Analysis");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        controlPanel.add(titleLabel);

        controlPanel.add(Box.createHorizontalStrut(30));

        loadButton = new JButton("Load Image");
        loadButton.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        loadButton.addActionListener(e -> loadImage());
        controlPanel.add(loadButton);

        JLabel deficiencyLabel = new JLabel("Type:");
        deficiencyLabel.setForeground(Color.WHITE);
        deficiencyLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        controlPanel.add(deficiencyLabel);

        deficiencyComboBox = new JComboBox<>(ColorVisionDeficiency.values());
        deficiencyComboBox.setSelectedItem(ColorVisionDeficiency.PROTANOPIA);
        deficiencyComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        controlPanel.add(deficiencyComboBox);

        processButton = new JButton("Process Image");
        processButton.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        processButton.setEnabled(false);
        processButton.addActionListener(e -> processImage());
        controlPanel.add(processButton);

        analyzeButton = new JButton("Analyze Contrast");
        analyzeButton.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        analyzeButton.setEnabled(false);
        analyzeButton.addActionListener(e -> analyzeImage());
        controlPanel.add(analyzeButton);

        add(controlPanel, BorderLayout.NORTH);

        // Center panel with two image panels
        JPanel imageDisplayPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        imageDisplayPanel.setBackground(Color.WHITE);
        imageDisplayPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Original image panel
        JPanel originalContainer = new JPanel(new BorderLayout());
        originalContainer.setBackground(Color.WHITE);
        originalContainer.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(70, 130, 180), 2),
                "Original Image",
                0, 0,
                new Font("Segoe UI", Font.BOLD, 14),
                new Color(70, 130, 180)
        ));
        originalPanel = new ImagePanel();
        originalContainer.add(originalPanel, BorderLayout.CENTER);
        imageDisplayPanel.add(originalContainer);

        // Simulated image panel
        JPanel simulatedContainer = new JPanel(new BorderLayout());
        simulatedContainer.setBackground(Color.WHITE);
        simulatedContainer.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(70, 130, 180), 2),
                "Simulated View",
                0, 0,
                new Font("Segoe UI", Font.BOLD, 14),
                new Color(70, 130, 180)
        ));
        simulatedPanel = new ImagePanel();
        simulatedContainer.add(simulatedPanel, BorderLayout.CENTER);
        imageDisplayPanel.add(simulatedContainer);

        add(imageDisplayPanel, BorderLayout.CENTER);

        // Bottom panel for analysis results
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(Color.WHITE);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel analysisLabel = new JLabel("Analysis Results:");
        analysisLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        bottomPanel.add(analysisLabel, BorderLayout.NORTH);

        analysisArea = new JTextArea(5, 50);
        analysisArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        analysisArea.setEditable(false);
        analysisArea.setLineWrap(true);
        analysisArea.setWrapStyleWord(true);
        analysisArea.setText("Load an image to begin analysis...");
        JScrollPane scrollPane = new JScrollPane(analysisArea);
        bottomPanel.add(scrollPane, BorderLayout.CENTER);

        statusLabel = new JLabel("Ready");
        statusLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        statusLabel.setForeground(Color.GRAY);
        bottomPanel.add(statusLabel, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void loadImage() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
                "Image files", "jpg", "jpeg", "png", "gif", "bmp"));

        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try {
                originalImage = ImageIO.read(file);
                if (originalImage != null) {
                    originalPanel.setImage(originalImage);
                    processButton.setEnabled(true);
                    statusLabel.setText("Image loaded: " + file.getName());
                    analysisArea.setText("Image loaded successfully. Click 'Process Image' to simulate colorblindness.");
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Failed to load image. Please try another file.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Error loading image: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private void processImage() {
        if (originalImage == null) {
            return;
        }

        ColorVisionDeficiency deficiency = (ColorVisionDeficiency) deficiencyComboBox.getSelectedItem();
        statusLabel.setText("Processing with " + deficiency.getDisplayName() + "...");

        // Process in background to keep UI responsive
        SwingWorker<BufferedImage, Void> worker = new SwingWorker<BufferedImage, Void>() {
            @Override
            protected BufferedImage doInBackground() {
                return ColorSimulator.simulate(originalImage, deficiency);
            }

            @Override
            protected void done() {
                try {
                    simulatedImage = get();
                    simulatedPanel.setImage(simulatedImage);
                    analyzeButton.setEnabled(true);
                    statusLabel.setText("Processing complete");
                    analysisArea.setText(
                            "Simulation complete for " + deficiency.getDisplayName() + ".\n" +
                                    "Click 'Analyze Contrast' to identify potential accessibility issues."
                    );
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(SimulationPanel.this,
                            "Error processing image: " + ex.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                    ex.printStackTrace();
                }
            }
        };
        worker.execute();
    }

    private void analyzeImage() {
        if (originalImage == null || simulatedImage == null) {
            return;
        }

        statusLabel.setText("Analyzing contrast...");

        SwingWorker<String, Void> worker = new SwingWorker<String, Void>() {
            @Override
            protected String doInBackground() {
                return ColorAnalyzer.analyze(originalImage, simulatedImage);
            }

            @Override
            protected void done() {
                try {
                    String analysis = get();
                    analysisArea.setText(analysis);
                    statusLabel.setText("Analysis complete");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(SimulationPanel.this,
                            "Error analyzing image: " + ex.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                    ex.printStackTrace();
                }
            }
        };
        worker.execute();
    }
}
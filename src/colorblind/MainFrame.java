package colorblind;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;

public class MainFrame extends JFrame {
    private JTabbedPane tabbedPane;
    private JPanel welcomePanel;
    private TestPanel testPanel;
    private SimulationPanel simulationPanel;

    public MainFrame() {
        setTitle("Colorblind UI Assistant");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1920, 1080);
        setExtendedState(6);
        setLocationRelativeTo(null);

        initComponents();
    }

    private void initComponents() {
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        // Tab 1: Welcome
        welcomePanel = createWelcomePanel();
        tabbedPane.addTab("Welcome", welcomePanel);

        // Tab 2: Diagnostic Test
        testPanel = new TestPanel();
        tabbedPane.addTab("Diagnostic Test", testPanel);

        // Tab 3: Simulation
        simulationPanel = new SimulationPanel();
        tabbedPane.addTab("Image Simulation", simulationPanel);

        add(tabbedPane);
    }

    private JPanel createWelcomePanel() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);

        // TOP: Hero Header with Gradient
        JPanel heroHeader = createHeroHeader();
        mainPanel.add(heroHeader, BorderLayout.NORTH);

        // CENTER: Content Split (Left: Text/Buttons, Right: Abstract Visual)
        JPanel contentPanel = new JPanel(new GridLayout(1, 2, 0, 0));
        contentPanel.setBackground(Color.WHITE);

        // LEFT: Text Content
        JPanel leftPanel = createLeftContentPanel();
        contentPanel.add(leftPanel);

        // RIGHT: Abstract Graphics
        JPanel rightPanel = createAbstractVisualPanel();
        contentPanel.add(rightPanel);

        mainPanel.add(contentPanel, BorderLayout.CENTER);

        // BOTTOM: Footer
        JPanel footerPanel = createFooter();
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        return mainPanel;
    }

    private JPanel createHeroHeader() {
        JPanel header = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int w = getWidth();
                int h = getHeight();

                // Multi-stop gradient: Deep blue to steel blue to lighter blue
                GradientPaint gradient = new GradientPaint(
                        0, 0, new Color(30, 60, 114),
                        w, h, new Color(70, 130, 180)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, w, h);

                // Add subtle geometric pattern overlay
                g2d.setColor(new Color(255, 255, 255, 15));
                for (int i = 0; i < w; i += 60) {
                    for (int j = 0; j < h; j += 60) {
                        g2d.fillOval(i - 10, j - 10, 40, 40);
                    }
                }

                // Add accent line at bottom
                g2d.setColor(new Color(255, 255, 255, 100));
                g2d.setStroke(new BasicStroke(3));
                g2d.drawLine(0, h - 3, w, h - 3);
            }
        };
        header.setPreferredSize(new Dimension(1200, 120));
        header.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        // Title with shadow effect
        JLabel titleLabel = new JLabel("Colorblind UI Assistant");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 48));
        titleLabel.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 5, 0);
        header.add(titleLabel, gbc);

        // Subtitle
        JLabel subtitleLabel = new JLabel("Empowering Accessible Design for Everyone");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        subtitleLabel.setForeground(new Color(220, 235, 255));
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 0, 0);
        header.add(subtitleLabel, gbc);

        return header;
    }

    private JPanel createLeftContentPanel() {
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new GridBagLayout());
        leftPanel.setBackground(Color.WHITE);
        leftPanel.setBorder(BorderFactory.createEmptyBorder(40, 50, 40, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Welcome text
        JLabel welcomeLabel = new JLabel("Welcome!");
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        welcomeLabel.setForeground(new Color(50, 50, 50));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 20, 0);
        leftPanel.add(welcomeLabel, gbc);

        // Description
        String descText = "This application helps designers and developers understand " +
                "how their visual content appears to users with color vision deficiencies. " +
                "Approximately 8% of men and 0.5% of women experience some form of colorblindness.";

        JTextArea descArea = new JTextArea(descText);
        descArea.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        descArea.setForeground(new Color(80, 80, 80));
        descArea.setEditable(false);
        descArea.setOpaque(false);
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);
        descArea.setPreferredSize(new Dimension(450, 80));
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 30, 0);
        leftPanel.add(descArea, gbc);

        // Feature cards
        JPanel featuresPanel = createFeatureCards();
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 35, 0);
        leftPanel.add(featuresPanel, gbc);

        // CTA Button with hover effect
        JButton startButton = new ModernButton("Start Diagnostic Test");
        startButton.addActionListener(e -> tabbedPane.setSelectedIndex(1));
        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 15, 0);
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;
        leftPanel.add(startButton, gbc);

        // Secondary info
        JLabel secondaryLabel = new JLabel("or explore the Image Simulation tab");
        secondaryLabel.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        secondaryLabel.setForeground(new Color(120, 120, 120));
        gbc.gridy = 4;
        gbc.insets = new Insets(0, 0, 0, 0);
        leftPanel.add(secondaryLabel, gbc);

        return leftPanel;
    }

    private JPanel createFeatureCards() {
        JPanel cardsPanel = new JPanel();
        cardsPanel.setLayout(new BoxLayout(cardsPanel, BoxLayout.Y_AXIS));
        cardsPanel.setOpaque(false);

        String[][] features = {
                {" ", "Diagnostic Test", "Identify your color vision type"},
                {" ", "Image Simulation", "Visualize different color deficiencies"},
                {" ", "Accessibility Analysis", "Get actionable recommendations"}
        };

        for (String[] feature : features) {
            JPanel card = createFeatureCard(feature[0], feature[1], feature[2]);
            cardsPanel.add(card);
            cardsPanel.add(Box.createVerticalStrut(10));
        }

        return cardsPanel;
    }

    /**
     * Creates a single feature card with icon, title, and description
     */
    private JPanel createFeatureCard(String icon, String title, String description) {
        JPanel card = new JPanel(new BorderLayout(15, 0));
        card.setBackground(new Color(248, 250, 252));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 230, 240), 1),
                BorderFactory.createEmptyBorder(12, 15, 12, 15)
        ));
        card.setMaximumSize(new Dimension(450, 70));

        // Icon label
        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI", Font.PLAIN, 28));
        card.add(iconLabel, BorderLayout.WEST);

        // Text container
        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        titleLabel.setForeground(new Color(40, 40, 40));
        textPanel.add(titleLabel);

        JLabel descLabel = new JLabel(description);
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        descLabel.setForeground(new Color(100, 100, 100));
        textPanel.add(descLabel);

        card.add(textPanel, BorderLayout.CENTER);

        return card;
    }

    /**
     * Creates the right panel with abstract color vision graphics
     */
    private JPanel createAbstractVisualPanel() {
        JPanel rightPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

                int w = getWidth();
                int h = getHeight();

                // Background gradient
                GradientPaint bgGradient = new GradientPaint(
                        0, 0, new Color(250, 252, 255),
                        w, h, new Color(235, 245, 255)
                );
                g2d.setPaint(bgGradient);
                g2d.fillRect(0, 0, w, h);

                // Draw abstract "Eye" visualization
                drawStylizedEye(g2d, w / 2, h / 2 - 50);

                // Draw color spectrum visualization below eye
                drawColorSpectrum(g2d, w / 2, h / 2 + 120);
            }

            private void drawStylizedEye(Graphics2D g2d, int centerX, int centerY) {
                // Outer eye shape (almond)
                Path2D eyeShape = new Path2D.Double();
                eyeShape.moveTo(centerX - 120, centerY);
                eyeShape.curveTo(centerX - 120, centerY - 60, centerX - 60, centerY - 80, centerX, centerY - 80);
                eyeShape.curveTo(centerX + 60, centerY - 80, centerX + 120, centerY - 60, centerX + 120, centerY);
                eyeShape.curveTo(centerX + 120, centerY + 60, centerX + 60, centerY + 80, centerX, centerY + 80);
                eyeShape.curveTo(centerX - 60, centerY + 80, centerX - 120, centerY + 60, centerX - 120, centerY);
                eyeShape.closePath();

                // Fill with gradient
                GradientPaint eyeGradient = new GradientPaint(
                        centerX - 120, centerY - 80, new Color(70, 130, 180),
                        centerX + 120, centerY + 80, new Color(100, 160, 210)
                );
                g2d.setPaint(eyeGradient);
                g2d.fill(eyeShape);

                // Iris (outer circle)
                RadialGradientPaint irisGradient = new RadialGradientPaint(
                        centerX, centerY, 50,
                        new float[]{0.0f, 0.6f, 1.0f},
                        new Color[]{
                                new Color(50, 150, 200),
                                new Color(70, 130, 180),
                                new Color(40, 80, 120)
                        }
                );
                g2d.setPaint(irisGradient);
                g2d.fillOval(centerX - 50, centerY - 50, 100, 100);

                // Pupil
                RadialGradientPaint pupilGradient = new RadialGradientPaint(
                        centerX, centerY - 5, 25,
                        new float[]{0.0f, 0.8f, 1.0f},
                        new Color[]{
                                new Color(20, 20, 30),
                                new Color(10, 10, 20),
                                new Color(0, 0, 0)
                        }
                );
                g2d.setPaint(pupilGradient);
                g2d.fillOval(centerX - 25, centerY - 25, 50, 50);

                // Light reflection
                g2d.setColor(new Color(255, 255, 255, 180));
                g2d.fillOval(centerX - 15, centerY - 20, 18, 18);
                g2d.setColor(new Color(255, 255, 255, 100));
                g2d.fillOval(centerX + 8, centerY - 12, 10, 10);

                // Eye outline
                g2d.setColor(new Color(30, 60, 90));
                g2d.setStroke(new BasicStroke(3));
                g2d.draw(eyeShape);
            }

            private void drawColorSpectrum(Graphics2D g2d, int centerX, int centerY) {
                // Draw color vision spectrum bars
                Color[] spectrumColors = {
                        new Color(255, 80, 80),    // Red
                        new Color(255, 160, 80),   // Orange
                        new Color(255, 220, 80),   // Yellow
                        new Color(120, 220, 120),  // Green
                        new Color(80, 180, 255),   // Blue
                        new Color(140, 100, 220)   // Purple
                };

                int barWidth = 35;
                int barHeight = 80;
                int spacing = 8;
                int totalWidth = (barWidth + spacing) * spectrumColors.length - spacing;
                int startX = centerX - totalWidth / 2;

                for (int i = 0; i < spectrumColors.length; i++) {
                    int x = startX + i * (barWidth + spacing);

                    // Shadow
                    g2d.setColor(new Color(0, 0, 0, 30));
                    g2d.fillRoundRect(x + 2, centerY + 2, barWidth, barHeight, 8, 8);

                    // Gradient fill
                    GradientPaint barGradient = new GradientPaint(
                            x, centerY, spectrumColors[i],
                            x, centerY + barHeight, spectrumColors[i].darker()
                    );
                    g2d.setPaint(barGradient);
                    g2d.fillRoundRect(x, centerY, barWidth, barHeight, 8, 8);

                    // Highlight
                    g2d.setColor(new Color(255, 255, 255, 60));
                    g2d.fillRoundRect(x + 3, centerY + 3, barWidth - 6, barHeight / 3, 5, 5);
                }

                // Label
                g2d.setColor(new Color(100, 100, 100));
                g2d.setFont(new Font("Segoe UI", Font.PLAIN, 13));
                String label = "Color Vision Spectrum";
                FontMetrics fm = g2d.getFontMetrics();
                int labelWidth = fm.stringWidth(label);
                g2d.drawString(label, centerX - labelWidth / 2, centerY + barHeight + 25);
            }
        };

        rightPanel.setBackground(Color.WHITE);
        return rightPanel;
    }

    /**
     * Creates footer with additional info
     */
    private JPanel createFooter() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER));
        footer.setBackground(new Color(248, 250, 252));
        footer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 230, 240)),
                BorderFactory.createEmptyBorder(12, 0, 12, 0)
        ));

        JLabel footerLabel = new JLabel("💡 Creating accessible designs benefits all users");
        footerLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        footerLabel.setForeground(new Color(100, 100, 100));
        footer.add(footerLabel);

        return footer;
    }

    /**
     * Modern styled button with rounded appearance and hover effect
     */
    private class ModernButton extends JButton {
        private boolean isHovered = false;
        private final Color baseColor = new Color(70, 130, 180);
        private final Color hoverColor = new Color(85, 145, 195);

        public ModernButton(String text) {
            super(text);
            setFont(new Font("Segoe UI", Font.BOLD, 16));
            setForeground(Color.WHITE);
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setPreferredSize(new Dimension(240, 50));
            setCursor(new Cursor(Cursor.HAND_CURSOR));

            addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseEntered(java.awt.event.MouseEvent e) {
                    isHovered = true;
                    repaint();
                }

                @Override
                public void mouseExited(java.awt.event.MouseEvent e) {
                    isHovered = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // Shadow
            g2d.setColor(new Color(0, 0, 0, 40));
            g2d.fillRoundRect(2, 3, getWidth() - 2, getHeight() - 2, 25, 25);

            // Button background
            Color bgColor = isHovered ? hoverColor : baseColor;
            GradientPaint gradient = new GradientPaint(
                    0, 0, bgColor,
                    0, getHeight(), bgColor.darker()
            );
            g2d.setPaint(gradient);
            g2d.fillRoundRect(0, 0, getWidth() - 2, getHeight() - 3, 25, 25);

            // Highlight
            g2d.setColor(new Color(255, 255, 255, 40));
            g2d.fillRoundRect(3, 3, getWidth() - 8, getHeight() / 2 - 3, 22, 22);

            super.paintComponent(g);
        }
    }
}
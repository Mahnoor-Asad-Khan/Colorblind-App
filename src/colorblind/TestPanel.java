// FILE: TestPanel.java
package colorblind;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Enhanced Diagnostic Test Panel with 10 questions and modern UI.
 */
public class TestPanel extends JPanel {
    private List<Question> questions;
    private int currentQuestionIndex = 0;
    private int scoreProtan = 0;
    private int scoreDeutan = 0;
    private int scoreTritan = 0;
    private int scoreNormal = 0;

    private JPanel questionPanel;
    private JLabel questionLabel;
    private JPanel optionsPanel;
    private JButton option1, option2, option3;
    private JProgressBar progressBar;
    private JLabel progressLabel;

    public TestPanel() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        initQuestions();
        initComponents();
        loadQuestion(0);
    }

    private void initComponents() {
        // --- Top: Header with Progress ---
        JPanel headerContainer = new JPanel(new BorderLayout());
        headerContainer.setBackground(new Color(70, 130, 180));

        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        headerPanel.setBackground(new Color(70, 130, 180));
        JLabel title = new JLabel("Color Vision Diagnostic Test");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        headerPanel.add(title);
        headerContainer.add(headerPanel, BorderLayout.NORTH);

        // Progress Bar Section
        JPanel progressPanel = new JPanel(new BorderLayout(10, 5));
        progressPanel.setBackground(new Color(70, 130, 180));
        progressPanel.setBorder(BorderFactory.createEmptyBorder(5, 50, 15, 50));

        progressLabel = new JLabel("Question 1 of 10");
        progressLabel.setForeground(Color.WHITE);
        progressLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        progressLabel.setHorizontalAlignment(SwingConstants.CENTER);
        progressPanel.add(progressLabel, BorderLayout.NORTH);

        progressBar = new JProgressBar(0, 10);
        progressBar.setValue(0);
        progressBar.setStringPainted(true);
        progressBar.setFont(new Font("Segoe UI", Font.BOLD, 12));
        progressBar.setForeground(new Color(100, 200, 100));
        progressBar.setBackground(new Color(50, 90, 130));
        progressBar.setPreferredSize(new Dimension(600, 25));
        progressPanel.add(progressBar, BorderLayout.CENTER);

        headerContainer.add(progressPanel, BorderLayout.SOUTH);
        add(headerContainer, BorderLayout.NORTH);

        // --- Center: Card-Style Test Image Container ---
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setBackground(new Color(245, 248, 250));
        centerWrapper.setBorder(BorderFactory.createEmptyBorder(30, 30, 20, 30));

        JPanel cardPanel = new JPanel(new BorderLayout());
        cardPanel.setBackground(Color.WHITE);
        cardPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 210, 220), 2),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        cardPanel.setPreferredSize(new Dimension(500, 400));

        questionPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawIshiharaPlate(g, getWidth(), getHeight());
            }
        };
        questionPanel.setBackground(Color.WHITE);
        questionPanel.setPreferredSize(new Dimension(450, 350));

        cardPanel.add(questionPanel, BorderLayout.CENTER);
        centerWrapper.add(cardPanel);
        add(centerWrapper, BorderLayout.CENTER);

        // --- Bottom: Question & Modern Buttons ---
        JPanel bottomContainer = new JPanel(new BorderLayout());
        bottomContainer.setBackground(Color.WHITE);
        bottomContainer.setBorder(BorderFactory.createEmptyBorder(10, 40, 30, 40));

        questionLabel = new JLabel("", SwingConstants.CENTER);
        questionLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        questionLabel.setForeground(new Color(50, 50, 50));
        bottomContainer.add(questionLabel, BorderLayout.NORTH);

        optionsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 20));
        optionsPanel.setBackground(Color.WHITE);

        option1 = createModernOptionButton();
        option2 = createModernOptionButton();
        option3 = createModernOptionButton();

        optionsPanel.add(option1);
        optionsPanel.add(option2);
        optionsPanel.add(option3);

        bottomContainer.add(optionsPanel, BorderLayout.CENTER);
        add(bottomContainer, BorderLayout.SOUTH);
    }

    private JButton createModernOptionButton() {
        JButton btn = new JButton() {
            private boolean isHovered = false;

            {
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
                g2d.setColor(new Color(0, 0, 0, 30));
                g2d.fillRoundRect(2, 3, getWidth() - 2, getHeight() - 2, 15, 15);

                // Button background
                Color bgColor = isHovered ? new Color(85, 145, 195) : new Color(70, 130, 180);
                g2d.setColor(bgColor);
                g2d.fillRoundRect(0, 0, getWidth() - 2, getHeight() - 3, 15, 15);

                // Border
                g2d.setColor(new Color(50, 100, 150));
                g2d.setStroke(new BasicStroke(1.5f));
                g2d.drawRoundRect(0, 0, getWidth() - 3, getHeight() - 4, 15, 15);

                super.paintComponent(g);
            }
        };

        btn.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btn.setForeground(Color.WHITE);
        btn.setPreferredSize(new Dimension(180, 55));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return btn;
    }

    private void initQuestions() {
        questions = new ArrayList<>();

        // Question 1: Red/Green Test - Easy (Protanopia)
        questions.add(new Question("12",
                new Color(220, 60, 60),  // Reddish background
                new Color(60, 160, 60),  // Greenish text
                "12", "Normal",
                "Nothing", "Protan",
                "17", "Random"));

        // Question 2: Red/Green Test - Medium (Deuteranopia)
        questions.add(new Question("8",
                new Color(210, 180, 140), // Tan/Reddish
                new Color(60, 170, 60),   // Green
                "3", "Random",
                "8", "Normal",
                "Nothing", "Deutan"));

        // Question 3: Blue/Yellow Test (Tritanopia)
        questions.add(new Question("5",
                new Color(100, 100, 100), // Grey
                new Color(200, 200, 50),  // Yellow
                "Nothing", "Tritan",
                "6", "Random",
                "5", "Normal"));

        // Question 4: Protanopia Specific - Deep Red
        questions.add(new Question("29",
                new Color(180, 60, 60),   // Deep Red
                new Color(80, 80, 80),    // Dark Grey
                "29", "Normal",
                "70", "Random",
                "Nothing", "Protan"));

        // Question 5: Deuteranopia Specific - Green Confusion
        questions.add(new Question("45",
                new Color(200, 120, 70),  // Orange/Brown
                new Color(70, 150, 70),   // Green
                "45", "Normal",
                "Nothing", "Deutan",
                "48", "Random"));

        // Question 6: Tritanopia - Blue/Green Confusion
        questions.add(new Question("73",
                new Color(80, 180, 180),  // Cyan/Blue-Green
                new Color(180, 180, 80),  // Yellow-Green
                "73", "Normal",
                "78", "Random",
                "Nothing", "Tritan"));

        // Question 7: Red/Green - Subtle Difference
        questions.add(new Question("6",
                new Color(190, 90, 90),   // Muted Red
                new Color(90, 180, 90),   // Muted Green
                "6", "Normal",
                "Nothing", "Protan",
                "8", "Random"));

        // Question 8: Deuteranopia - Brown/Green
        questions.add(new Question("15",
                new Color(150, 100, 70),  // Brown
                new Color(80, 140, 80),   // Dark Green
                "Nothing", "Deutan",
                "15", "Normal",
                "16", "Random"));

        // Question 9: Tritanopia - Purple/Blue
        questions.add(new Question("42",
                new Color(120, 80, 160),  // Purple
                new Color(80, 120, 200),  // Blue
                "Nothing", "Tritan",
                "42", "Normal",
                "44", "Random"));

        // Question 10: Combined Red/Green Challenge
        questions.add(new Question("97",
                new Color(200, 80, 80),   // Red
                new Color(80, 180, 100),  // Green
                "97", "Normal",
                "Nothing", "Protan",
                "87", "Deutan"));
    }

    private void loadQuestion(int index) {
        if (index >= questions.size()) {
            showResult();
            return;
        }

        Question q = questions.get(index);
        currentQuestionIndex = index;

        // Update progress
        progressBar.setValue(index);
        progressLabel.setText("Question " + (index + 1) + " of 10");

        questionLabel.setText("What number do you see in the circle?");

        setupButton(option1, q.opt1, q.type1);
        setupButton(option2, q.opt2, q.type2);
        setupButton(option3, q.opt3, q.type3);

        questionPanel.repaint();
    }

    private void setupButton(JButton btn, String text, String type) {
        btn.setText(text);
        for (ActionListener al : btn.getActionListeners()) btn.removeActionListener(al);

        btn.addActionListener(e -> {
            if (type.equals("Protan")) scoreProtan++;
            else if (type.equals("Deutan")) scoreDeutan++;
            else if (type.equals("Tritan")) scoreTritan++;
            else if (type.equals("Normal")) scoreNormal++;

            loadQuestion(currentQuestionIndex + 1);
        });
    }

    private void showResult() {
        removeAll();
        setLayout(new BorderLayout());

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(70, 130, 180));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JLabel headerLabel = new JLabel("Test Complete");
        headerLabel.setForeground(Color.WHITE);
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        headerPanel.add(headerLabel);
        add(headerPanel, BorderLayout.NORTH);

        // Results Content
        JPanel contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 30, 15, 30);
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        String resultText;
        String details;
        String recommendations;
        Color resultColor;

        // Priority-based result calculation
        if (scoreTritan > 0) {
            resultText = "Possible Tritanopia (Blue-Yellow Color Blindness)";
            details = "You identified Red/Green plates correctly but struggled with Blue/Yellow variations. " +
                    "This suggests difficulty distinguishing between blue and yellow hues.";
            recommendations = "• Use high contrast between blue and yellow elements\n" +
                    "• Consider using red/green combinations instead\n" +
                    "• Add patterns or textures to blue/yellow distinctions";
            resultColor = new Color(100, 150, 200);
        }
        else if (scoreProtan > 0 || scoreDeutan > 0) {
            if (scoreProtan >= scoreDeutan) {
                resultText = "Possible Protanopia (Red Color Blindness)";
                details = "You struggled with Red perception. Protanopia affects about 1% of males and " +
                        "makes it difficult to distinguish between red and dark colors, or red and green.";
                recommendations = "• Avoid red/green color combinations\n" +
                        "• Use blue/yellow or blue/orange palettes\n" +
                        "• Increase brightness contrast for red elements";
                resultColor = new Color(220, 100, 100);
            } else {
                resultText = "Possible Deuteranopia (Green Color Blindness)";
                details = "You struggled with Green perception. Deuteranopia is the most common form of " +
                        "color blindness, affecting about 5% of males. It causes difficulty distinguishing " +
                        "between red and green shades.";
                recommendations = "• Avoid red/green color combinations\n" +
                        "• Use blue/yellow or purple/orange palettes\n" +
                        "• Add labels to color-coded information";
                resultColor = new Color(100, 180, 100);
            }
        }
        else {
            resultText = "Normal Color Vision";
            details = "You identified all key numbers correctly across red, green, and blue-yellow tests. " +
                    "No significant color vision deficiency was detected. Your color perception appears to be normal.";
            recommendations = "• Continue creating accessible designs for others\n" +
                    "• Remember that 8% of males have some form of color blindness\n" +
                    "• Test your designs with simulation tools";
            resultColor = new Color(100, 180, 100);
        }

        // Result Card
        JPanel resultCard = new JPanel(new BorderLayout(15, 15));
        resultCard.setBackground(Color.WHITE);
        resultCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(resultColor, 3),
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
        ));
        resultCard.setMaximumSize(new Dimension(700, 500));

        // Result Title
        JLabel resHeader = new JLabel(resultText);
        resHeader.setFont(new Font("Segoe UI", Font.BOLD, 26));
        resHeader.setForeground(resultColor.darker());
        resHeader.setHorizontalAlignment(SwingConstants.CENTER);

        // Score Display
        JPanel scorePanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        scorePanel.setBackground(Color.WHITE);
        scorePanel.add(createScoreLabel("Normal: " + scoreNormal, new Color(100, 180, 100)));
        scorePanel.add(createScoreLabel("Protan: " + scoreProtan, new Color(220, 100, 100)));
        scorePanel.add(createScoreLabel("Deutan: " + scoreDeutan, new Color(100, 160, 100)));
        scorePanel.add(createScoreLabel("Tritan: " + scoreTritan, new Color(100, 150, 200)));

        // Details Text
        JTextArea resDetail = new JTextArea(details);
        resDetail.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        resDetail.setForeground(new Color(60, 60, 60));
        resDetail.setWrapStyleWord(true);
        resDetail.setLineWrap(true);
        resDetail.setEditable(false);
        resDetail.setOpaque(false);
        resDetail.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        // Recommendations
        JLabel recLabel = new JLabel("Recommendations:");
        recLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        recLabel.setForeground(new Color(70, 130, 180));

        JTextArea recDetail = new JTextArea(recommendations);
        recDetail.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        recDetail.setForeground(new Color(80, 80, 80));
        recDetail.setWrapStyleWord(true);
        recDetail.setLineWrap(true);
        recDetail.setEditable(false);
        recDetail.setOpaque(false);
        recDetail.setBorder(BorderFactory.createEmptyBorder(5, 0, 0, 0));

        // Assemble result card
        JPanel cardContent = new JPanel();
        cardContent.setLayout(new BoxLayout(cardContent, BoxLayout.Y_AXIS));
        cardContent.setBackground(Color.WHITE);
        cardContent.add(resHeader);
        cardContent.add(Box.createVerticalStrut(15));
        cardContent.add(scorePanel);
        cardContent.add(Box.createVerticalStrut(20));
        cardContent.add(resDetail);
        cardContent.add(Box.createVerticalStrut(20));
        cardContent.add(recLabel);
        cardContent.add(recDetail);

        resultCard.add(cardContent, BorderLayout.CENTER);

        gbc.gridy = 0;
        contentPanel.add(resultCard, gbc);

        // Retake Button
        JButton retryBtn = createStyledButton("Retake Test", new Color(70, 130, 180));
        retryBtn.addActionListener(e -> resetTest());
        gbc.gridy = 1;
        gbc.insets = new Insets(20, 30, 30, 30);
        contentPanel.add(retryBtn, gbc);

        add(contentPanel, BorderLayout.CENTER);

        // Footer
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(248, 250, 252));
        footerPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        JLabel footerLabel = new JLabel("Note: This is a screening tool. Consult an eye care professional for accurate diagnosis.");
        footerLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        footerLabel.setForeground(Color.GRAY);
        footerPanel.add(footerLabel);
        add(footerPanel, BorderLayout.SOUTH);

        revalidate();
        repaint();
    }

    private JLabel createScoreLabel(String text, Color color) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setForeground(color);
        label.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color, 2),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        return label;
    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton btn = new JButton(text) {
            private boolean isHovered = false;

            {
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

                Color currentColor = isHovered ? bgColor.brighter() : bgColor;
                g2d.setColor(currentColor);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);

                super.paintComponent(g);
            }
        };

        btn.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btn.setForeground(Color.WHITE);
        btn.setPreferredSize(new Dimension(220, 50));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return btn;
    }

    private void resetTest() {
        removeAll();
        scoreProtan = 0;
        scoreDeutan = 0;
        scoreTritan = 0;
        scoreNormal = 0;
        currentQuestionIndex = 0;
        setLayout(new BorderLayout());
        initComponents();
        loadQuestion(0);
        revalidate();
        repaint();
    }

    private void drawIshiharaPlate(Graphics g, int w, int h) {
        if (currentQuestionIndex >= questions.size()) return;
        Question q = questions.get(currentQuestionIndex);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int cx = w / 2;
        int cy = h / 2;
        int radius = Math.min(w, h) / 3;

        g2.setColor(Color.WHITE);
        g2.fillRect(0, 0, w, h);

        Random rand = new Random(currentQuestionIndex * 100L);

        // Draw background dots
        for (int i = 0; i < 600; i++) {
            double angle = rand.nextDouble() * 2 * Math.PI;
            double dist = rand.nextDouble() * radius;
            int x = (int) (cx + dist * Math.cos(angle));
            int y = (int) (cy + dist * Math.sin(angle));
            int size = 5 + rand.nextInt(15);

            Color base = q.bgColor;
            Color dotColor = new Color(
                    clamp(base.getRed() + rand.nextInt(40) - 20),
                    clamp(base.getGreen() + rand.nextInt(40) - 20),
                    clamp(base.getBlue() + rand.nextInt(40) - 20)
            );

            g2.setColor(dotColor);
            g2.fillOval(x - size / 2, y - size / 2, size, size);
        }

        // Draw the number
        g2.setFont(new Font("Arial", Font.BOLD, 140));
        FontMetrics fm = g2.getFontMetrics();
        int textW = fm.stringWidth(q.number);
        int textH = fm.getAscent();

        g2.setColor(q.fgColor);
        g2.drawString(q.number, cx - textW / 2, cy + textH / 3);

        // Draw foreground dots
        for (int i = 0; i < 300; i++) {
            double angle = rand.nextDouble() * 2 * Math.PI;
            double dist = rand.nextDouble() * radius;
            int x = (int) (cx + dist * Math.cos(angle));
            int y = (int) (cy + dist * Math.sin(angle));
            int size = 4 + rand.nextInt(10);

            if (rand.nextBoolean()) g2.setColor(q.bgColor);
            else g2.setColor(q.fgColor);

            g2.fillOval(x, y, size, size);
        }

        // Draw outer circle border
        g2.setColor(new Color(200, 200, 200));
        g2.setStroke(new BasicStroke(3));
        g2.drawOval(cx - radius, cy - radius, radius * 2, radius * 2);
    }

    private int clamp(int val) {
        return Math.max(0, Math.min(255, val));
    }

    private static class Question {
        String number;
        Color bgColor, fgColor;
        String opt1, type1, opt2, type2, opt3, type3;

        public Question(String n, Color bg, Color fg, String o1, String t1, String o2, String t2, String o3, String t3) {
            number = n;
            bgColor = bg;
            fgColor = fg;
            opt1 = o1;
            type1 = t1;
            opt2 = o2;
            type2 = t2;
            opt3 = o3;
            type3 = t3;
        }
    }
}
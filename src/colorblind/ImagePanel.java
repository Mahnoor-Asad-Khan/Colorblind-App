
package colorblind;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

/**
 * Custom JPanel that displays an image with proper aspect ratio preservation.
 */
public class ImagePanel extends JPanel {
    private BufferedImage image;
    private String placeholderText = "No image loaded";

    public ImagePanel() {
        setBackground(new Color(245, 245, 245));
        setPreferredSize(new Dimension(400, 400));
    }

    /**
     * Sets the image to display.
     */
    public void setImage(BufferedImage image) {
        this.image = image;
        repaint();
    }

    /**
     * Gets the current image.
     */
    public BufferedImage getImage() {
        return image;
    }

    /**
     * Sets the placeholder text displayed when no image is loaded.
     */
    public void setPlaceholderText(String text) {
        this.placeholderText = text;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2d.setRenderingHint(RenderingHints.KEY_RENDERING,
                RenderingHints.VALUE_RENDER_QUALITY);
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        if (image == null) {
            drawPlaceholder(g2d);
        } else {
            drawImage(g2d);
        }
    }

    /**
     * Draws a placeholder when no image is loaded.
     */
    private void drawPlaceholder(Graphics2D g2d) {
        int width = getWidth();
        int height = getHeight();

        // Draw border
        g2d.setColor(new Color(200, 200, 200));
        g2d.setStroke(new BasicStroke(2.0f, BasicStroke.CAP_BUTT,
                BasicStroke.JOIN_MITER, 10.0f, new float[] {10.0f}, 0.0f));
        g2d.drawRect(10, 10, width - 20, height - 20);

        // Draw text
        g2d.setColor(new Color(150, 150, 150));
        g2d.setFont(new Font("Segoe UI", Font.ITALIC, 16));
        FontMetrics fm = g2d.getFontMetrics();
        int textWidth = fm.stringWidth(placeholderText);
        int textHeight = fm.getHeight();
        g2d.drawString(placeholderText,
                (width - textWidth) / 2,
                (height + textHeight) / 2 - 5);
    }

    /**
     * Draws the image with proper aspect ratio.
     */
    private void drawImage(Graphics2D g2d) {
        int panelWidth = getWidth();
        int panelHeight = getHeight();
        int imageWidth = image.getWidth();
        int imageHeight = image.getHeight();

        // Calculate scaling to fit while maintaining aspect ratio
        double scaleX = (double) panelWidth / imageWidth;
        double scaleY = (double) panelHeight / imageHeight;
        double scale = Math.min(scaleX, scaleY);

        int scaledWidth = (int) (imageWidth * scale);
        int scaledHeight = (int) (imageHeight * scale);

        // Center the image
        int x = (panelWidth - scaledWidth) / 2;
        int y = (panelHeight - scaledHeight) / 2;

        // Draw the image
        g2d.drawImage(image, x, y, scaledWidth, scaledHeight, null);

        // Draw border around image
        g2d.setColor(new Color(200, 200, 200));
        g2d.setStroke(new BasicStroke(1.0f));
        g2d.drawRect(x - 1, y - 1, scaledWidth + 1, scaledHeight + 1);
    }
}
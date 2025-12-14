package colorblind;

import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;

/**
 * Analyzes images to detect potential accessibility issues for colorblind users.
 */
public class ColorAnalyzer {

    private static final double SIMILARITY_THRESHOLD = 30.0;
    private static final int SAMPLE_RATE = 5; // Check every 5th pixel for performance

    /**
     * Analyzes the difference between original and simulated images.
     * Returns a report of potential accessibility issues.
     */
    public static String analyze(BufferedImage original, BufferedImage simulated) {
        int width = Math.min(original.getWidth(), simulated.getWidth());
        int height = Math.min(original.getHeight(), simulated.getHeight());

        int totalPixels = 0;
        int problematicPixels = 0;
        Map<String, Integer> colorPairs = new HashMap<>();

        // Sample pixels to find colors that become indistinguishable
        for (int y = 0; y < height; y += SAMPLE_RATE) {
            for (int x = 0; x < width; x += SAMPLE_RATE) {
                // Get neighboring pixel
                if (x + SAMPLE_RATE < width) {
                    int rgb1 = original.getRGB(x, y);
                    int rgb2 = original.getRGB(x + SAMPLE_RATE, y);

                    // Check if these colors are different in original
                    double originalDistance = colorDistance(rgb1, rgb2);

                    if (originalDistance > SIMILARITY_THRESHOLD) {
                        // They're different in original, check simulated
                        int simRgb1 = simulated.getRGB(x, y);
                        int simRgb2 = simulated.getRGB(x + SAMPLE_RATE, y);

                        double simulatedDistance = colorDistance(simRgb1, simRgb2);

                        if (simulatedDistance < SIMILARITY_THRESHOLD) {
                            // Colors became too similar!
                            problematicPixels++;
                            String pair = formatColorPair(rgb1, rgb2);
                            colorPairs.put(pair, colorPairs.getOrDefault(pair, 0) + 1);
                        }
                    }
                    totalPixels++;
                }
            }
        }

        // Generate report
        StringBuilder report = new StringBuilder();
        report.append("=== Accessibility Analysis Report ===\n\n");

        double problemPercentage = totalPixels > 0 ?
                (problematicPixels * 100.0 / totalPixels) : 0;

        report.append(String.format("Pixels analyzed: %d\n", totalPixels));
        report.append(String.format("Potential issues found: %d (%.2f%%)\n\n",
                problematicPixels, problemPercentage));

        if (problemPercentage < 1.0) {
            report.append("✓ EXCELLENT: This image has minimal accessibility issues.\n");
            report.append("Most color combinations remain distinguishable.\n");
        } else if (problemPercentage < 5.0) {
            report.append("✓ GOOD: This image is relatively accessible.\n");
            report.append("Some color pairs may be difficult to distinguish.\n");
            report.append("Consider increasing contrast in critical areas.\n");
        } else if (problemPercentage < 15.0) {
            report.append("⚠ MODERATE: This image has some accessibility concerns.\n");
            report.append("Several color combinations become indistinguishable.\n");
            report.append("Recommendations:\n");
            report.append("• Increase contrast between adjacent colors\n");
            report.append("• Use patterns or textures in addition to color\n");
            report.append("• Add text labels to color-coded information\n");
        } else {
            report.append("✗ POOR: This image has significant accessibility issues.\n");
            report.append("Many colors become difficult or impossible to distinguish.\n");
            report.append("Strong recommendations:\n");
            report.append("• Redesign with higher contrast colors\n");
            report.append("• Avoid relying solely on color to convey information\n");
            report.append("• Use shapes, patterns, or text labels\n");
            report.append("• Test with colorblind-friendly palettes\n");
        }

        if (!colorPairs.isEmpty() && colorPairs.size() <= 5) {
            report.append("\nMost problematic color pairs:\n");
            colorPairs.entrySet().stream()
                    .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                    .limit(3)
                    .forEach(entry -> report.append("  • " + entry.getKey() +
                            " (occurs " + entry.getValue() + " times)\n"));
        }

        return report.toString();
    }

    /**
     * Calculates Euclidean distance between two colors in RGB space.
     */
    private static double colorDistance(int rgb1, int rgb2) {
        int r1 = (rgb1 >> 16) & 0xFF;
        int g1 = (rgb1 >> 8) & 0xFF;
        int b1 = rgb1 & 0xFF;

        int r2 = (rgb2 >> 16) & 0xFF;
        int g2 = (rgb2 >> 8) & 0xFF;
        int b2 = rgb2 & 0xFF;

        int dr = r1 - r2;
        int dg = g1 - g2;
        int db = b1 - b2;

        return Math.sqrt(dr * dr + dg * dg + db * db);
    }

    /**
     * Formats a color pair for display.
     */
    private static String formatColorPair(int rgb1, int rgb2) {
        String color1 = String.format("RGB(%d,%d,%d)",
                (rgb1 >> 16) & 0xFF, (rgb1 >> 8) & 0xFF, rgb1 & 0xFF);
        String color2 = String.format("RGB(%d,%d,%d)",
                (rgb2 >> 16) & 0xFF, (rgb2 >> 8) & 0xFF, rgb2 & 0xFF);
        return color1 + " vs " + color2;
    }
}

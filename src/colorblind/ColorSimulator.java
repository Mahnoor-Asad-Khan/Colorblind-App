// FILE: ColorSimulator.java
package colorblind;

import java.awt.image.BufferedImage;

/**
 * Implements color blindness simulation using transformation matrices.
 * Based on research by Brettel, Viénot, and Mollon.
 */
public class ColorSimulator {

    /**
     * Simulates how an image appears with a specific color vision deficiency.
     */
    public static BufferedImage simulate(BufferedImage original, ColorVisionDeficiency deficiency) {
        if (deficiency == ColorVisionDeficiency.NONE) {
            return copyImage(original);
        }

        int width = original.getWidth();
        int height = original.getHeight();
        BufferedImage result = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        double[][] matrix = getTransformationMatrix(deficiency);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int rgb = original.getRGB(x, y);
                int r = (rgb >> 16) & 0xFF;
                int g = (rgb >> 8) & 0xFF;
                int b = rgb & 0xFF;

                // Convert to linear RGB (approximate)
                double[] linear = gammaToLinear(r, g, b);

                // Apply transformation matrix
                double[] transformed = matrixMultiply(matrix, linear);

                // Convert back to sRGB
                int[] srgb = linearToGamma(transformed);

                // Clamp values
                int newR = clamp(srgb[0]);
                int newG = clamp(srgb[1]);
                int newB = clamp(srgb[2]);

                int newRgb = (newR << 16) | (newG << 8) | newB;
                result.setRGB(x, y, newRgb);
            }
        }

        return result;
    }

    /**
     * Returns the transformation matrix for a specific deficiency type.
     */
    private static double[][] getTransformationMatrix(ColorVisionDeficiency deficiency) {
        switch (deficiency) {
            case PROTANOPIA:
                // Protanopia (red-blind) transformation matrix
                return new double[][]{
                        {0.567, 0.433, 0.0},
                        {0.558, 0.442, 0.0},
                        {0.0, 0.242, 0.758}
                };

            case DEUTERANOPIA:
                // Deuteranopia (green-blind) transformation matrix
                return new double[][]{
                        {0.625, 0.375, 0.0},
                        {0.7, 0.3, 0.0},
                        {0.0, 0.3, 0.7}
                };

            case TRITANOPIA:
                // Tritanopia (blue-blind) transformation matrix
                return new double[][]{
                        {0.95, 0.05, 0.0},
                        {0.0, 0.433, 0.567},
                        {0.0, 0.475, 0.525}
                };

            default:
                // Identity matrix (no change)
                return new double[][]{
                        {1.0, 0.0, 0.0},
                        {0.0, 1.0, 0.0},
                        {0.0, 0.0, 1.0}
                };
        }
    }

    /**
     * Converts sRGB to linear RGB.
     */
    private static double[] gammaToLinear(int r, int g, int b) {
        double rLinear = gammaToLinearChannel(r / 255.0);
        double gLinear = gammaToLinearChannel(g / 255.0);
        double bLinear = gammaToLinearChannel(b / 255.0);
        return new double[]{rLinear, gLinear, bLinear};
    }

    private static double gammaToLinearChannel(double channel) {
        if (channel <= 0.04045) {
            return channel / 12.92;
        } else {
            return Math.pow((channel + 0.055) / 1.055, 2.4);
        }
    }

    /**
     * Converts linear RGB to sRGB.
     */
    private static int[] linearToGamma(double[] linear) {
        int r = (int) (linearToGammaChannel(linear[0]) * 255.0);
        int g = (int) (linearToGammaChannel(linear[1]) * 255.0);
        int b = (int) (linearToGammaChannel(linear[2]) * 255.0);
        return new int[]{r, g, b};
    }

    private static double linearToGammaChannel(double channel) {
        if (channel <= 0.0031308) {
            return channel * 12.92;
        } else {
            return 1.055 * Math.pow(channel, 1.0 / 2.4) - 0.055;
        }
    }

    /**
     * Multiplies a 3x3 matrix by a 3x1 vector.
     */
    private static double[] matrixMultiply(double[][] matrix, double[] vector) {
        double[] result = new double[3];
        for (int i = 0; i < 3; i++) {
            result[i] = matrix[i][0] * vector[0] +
                    matrix[i][1] * vector[1] +
                    matrix[i][2] * vector[2];
        }
        return result;
    }

    /**
     * Clamps a value between 0 and 255.
     */
    private static int clamp(int value) {
        return Math.max(0, Math.min(255, value));
    }

    /**
     * Creates a copy of a BufferedImage.
     */
    private static BufferedImage copyImage(BufferedImage source) {
        BufferedImage copy = new BufferedImage(
                source.getWidth(),
                source.getHeight(),
                BufferedImage.TYPE_INT_RGB
        );
        for (int y = 0; y < source.getHeight(); y++) {
            for (int x = 0; x < source.getWidth(); x++) {
                copy.setRGB(x, y, source.getRGB(x, y));
            }
        }
        return copy;
    }
}

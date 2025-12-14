// FILE: ColorVisionDeficiency.java
package colorblind;

/**
 * Enumeration of color vision deficiency types.
 */
public enum ColorVisionDeficiency {
    NONE("Normal Vision", "No color vision deficiency"),
    PROTANOPIA("Protanopia", "Red-blind (L-cone deficiency)"),
    DEUTERANOPIA("Deuteranopia", "Green-blind (M-cone deficiency)"),
    TRITANOPIA("Tritanopia", "Blue-blind (S-cone deficiency)");

    private final String displayName;
    private final String description;

    ColorVisionDeficiency(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
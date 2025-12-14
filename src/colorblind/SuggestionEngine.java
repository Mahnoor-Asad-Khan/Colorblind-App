package colorblind;

import java.util.ArrayList;
import java.util.List;

public class SuggestionEngine {
    public static List<String> generateSuggestions(List<ColorInfo> problems) {
        List<String> suggestions = new ArrayList<>();

        if (problems.isEmpty()) {
            suggestions.add("No issues found.");
            return suggestions;
        }
        suggestions.add("SUGGESTIONS FOR IMPROVEMENT:");
        suggestions.add("/n");
        suggestions.add("1. Increase Brightness Contrast:");
        suggestions.add("   Ensure one color is significantly lighter than the other.");
        suggestions.add("");
        suggestions.add("2. Add Visual Indicators:");
        suggestions.add("   Use patterns, borders, or text labels instead of relying on color.");
        suggestions.add("");
        suggestions.add("DETAILS OF CONFLICTS:");

        int count = 1;
        for (ColorInfo i : problems) {
            if (count > 5) break; // Limit to top 5
            suggestions.add(String.format("Conflict #%d: RGB(%d,%d,%d) is too similar to RGB(%d,%d,%d)",
                    count++, i.getR1(), i.getG1(), i.getB1(), i.getR2(), i.getG2(), i.getB2()));
        }

        if (problems.size() > 5) {
            suggestions.add("...and " + (problems.size() - 5) + " more conflicts.");
        }

        return suggestions;
    }
}
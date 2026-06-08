#  Colorblind UI Assistant

A desktop application that simulates how users with color vision deficiencies perceive UI elements and images and suggests accessible color alternatives.

Built with Java Swing as part of an AI/accessibility tooling project.

---

## What It Does

Many apps and websites are designed without colorblind users in mind. This tool lets designers and developers:

- **Load any image** and see it through the eyes of someone with a color vision deficiency
- **Simulate multiple types** of colorblindness in real time
- **Get color suggestions** from the built-in suggestion engine for more accessible alternatives
- **Test UI panels** for accessibility compliance visually

---

## Colorblindness Types Simulated

| Type | Description |
|---|---|
| **Protanopia** | Red color channel is absent |
| **Deuteranopia** | Green color channel is absent |
| **Tritanopia** | Blue color channel is absent |
| **Achromatopsia** | Complete absence of color vision (grayscale) |

---

## Screenshots

![alt text](image.png)

---

## Tech Stack

- **Language:** Java
- **GUI:** Java Swing
- **Image Processing:** Java AWT BufferedImage
- **IDE:** IntelliJ IDEA

---

## How to Run

### Requirements
- Java JDK 11 or higher
- IntelliJ IDEA (recommended) or any Java IDE

### Steps

**Option 1 : IntelliJ IDEA**
1. Clone the repository
2. Open the project in IntelliJ IDEA (`File → Open`)
3. Let IntelliJ index the project
4. Run `Main.java`

**Option 2 : Command Line**
```bash
# Clone the repo
git clone https://github.com/yourusername/colorblind.git
cd colorblind

# Compile
javac -d out src/colorblind/*.java

# Run
java -cp out colorblind.Main
```

---

## Project Structure

```
colorblind/
├── src/
│   └── colorblind/
│       ├── Main.java               # Entry point
│       ├── MainFrame.java          # Main application window
│       ├── ImagePanel.java         # Image display panel
│       ├── SimulationPanel.java    # Colorblindness simulation view
│       ├── TestPanel.java          # Accessibility testing panel
│       ├── ColorAnalyzer.java      # Pixel color analysis logic
│       ├── ColorSimulator.java     # Simulation algorithms
│       ├── ColorVisionDeficiency.java  # Deficiency type definitions
│       ├── ImageProcessor.java     # Image loading & processing
│       └── SuggestionEngine.java   # Accessible color recommendations
├── demo_images/                    # Sample images for testing
└── README.md
```

---

## How It Works

1. **ImageProcessor** loads the image and converts it into a pixel matrix
2. **ColorAnalyzer** extracts color data from each pixel
3. **ColorSimulator** applies a color transformation matrix based on the selected deficiency type
4. **SuggestionEngine** compares the original palette against WCAG accessibility guidelines and recommends alternatives
5. The result is rendered across **SimulationPanel** and **TestPanel** in the GUI

---

## Why This Matters

Over **300 million people** worldwide have some form of color vision deficiency. Most digital interfaces are designed without them in mind. This tool bridges that gap by making it easy to test and fix accessibility issues before shipping.

---

## Author and Contributors

**Hussain Hayat** : AI student & developer at COMSATS University Islamabad
 
**Muhammad Badar** : AI student & developer at COMSATS University Islamabad
[LinkedIn](https://linkedin.com/in/muhammad-badar-bin-sarfraz-2b178b300/) 

**Mahnoor Asad Khan** : AI student & developer at COMSATS University Islamabad  
 [LinkedIn](https://linkedin.com/in/mahnoor-asad-khan-134443323/)

---

## License

This project is open source and available under the [MIT License](LICENSE).

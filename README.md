# 🧮 Modern Android Calculator App

A beautiful, premium Android calculator application built with a curated dark-space theme, featuring real-time expression evaluation, syntax validation, and smooth animations.

---

## ✨ Features

- **⚡ Live Preview Evaluation**: Watch your results update instantly in real-time as you type, before even pressing the equals button.
- **🎨 Premium Dark Theme**: Curated Slate & Space Blue color palette with vibrant Pink, Mint, and Purple Material accents.
- **⚙️ Complete Operator Precedence**: Evaluates math expressions with correct order of operations (Multiplication, Division, and Modulo/Percent first, followed by Addition and Subtraction).
- **🛡️ Robust Input Validation**:
  - Prevents multiple decimal points in a single number (e.g., `5.5.5` is blocked).
  - Prevents consecutive operator placement (automatically replaces the previous operator).
  - Prevents invalid leading operators (like `*`, `/`, or `%`).
  - Handles edge-cases gracefully, such as **division-by-zero** (displays "Error" or blocks it) and incomplete trailing operators.
- **📱 Clean Layout**: Material Design components with large touch targets, rounded buttons (`20dp` corner radius), and high-contrast typography.

---

## 🎨 Theme & Color Palette

The interface is built using a modern Dark Space aesthetic:
- **Primary Background**: `#0F111E` (Deep Space Blue)
- **Display Card**: `#181B2B` (Slate Navy)
- **Keypad**:
  - Numbers: `#1E2235` (Slate Gray)
  - Operators: `#292F4C` (Deep Blue Slate)
  - Functions (`C`, `⌫`): `#3D4566` (Medium Gray-Blue)
- **Vibrant Accents**:
  - Clear/Reset: `#FF527F` (Rose Pink)
  - Backspace: `#00D4AA` (Mint Teal)
  - Operators/Equal: `#9B6DFF` (Electric Purple)

---

## 🛠️ Technology Stack

- **Platform**: Android
- **Language**: Java 8 (Version 1.8)
- **UI Toolkit**: XML layouts with Material Components (`com.google.android.material:material`)
- **Min SDK**: API Level 24 (Android 7.0)
- **Target SDK**: API Level 34 (Android 14)
- **Build System**: Gradle 8.x

---

## 📂 Project Structure

```text
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/oasis/calculator/
│   │   │   │   └── MainActivity.java       # Expression parser, token validator, & UI interaction
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   │   └── activity_main.xml   # Calculator keypad layout and screen display
│   │   │   │   └── values/
│   │   │   │       ├── colors.xml          # Color definitions for the Space-dark theme
│   │   │   │       ├── strings.xml         # App name and resource strings
│   │   │   │       └── themes.xml          # App themes and actionbar settings
│   │   │   └── AndroidManifest.xml         # Main Android application manifest
│   │   └── build.gradle                    # App-level build configurations & dependencies
├── build.gradle                            # Project-level build configuration
├── settings.gradle                         # Gradle module definitions
└── .gitignore                              # Git exclusion settings
```

---

## 🚀 How to Run & Build

### Prerequisites
- [Android Studio (Koala or newer)](https://developer.android.com/studio)
- JDK 17 (recommended for Gradle build tool compatibility)

### Option 1: Using Android Studio
1. Clone or download this repository.
2. Open Android Studio and select **File > Open**.
3. Choose the project root directory containing `settings.gradle`.
4. Wait for Gradle sync to complete successfully.
5. Connect your Android device via USB (with Developer Mode & USB Debugging enabled) or start a Virtual Device (AVD).
6. Click the **Run** button (green play icon) or press `Shift + F10`.

### Option 2: Using the Command Line
You can build the debug APK directly using the Gradle wrapper:

**Windows PowerShell:**
```powershell
.\gradlew.bat assembleDebug
```

**Linux / macOS:**
```bash
./gradlew assembleDebug
```

The compiled APK will be generated at:  
`app/build/outputs/apk/debug/app-debug.apk`

---

## 📝 License
This project is for educational purposes. Feel free to modify and build upon it!

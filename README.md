# Astrid OS UI - Jetpack Compose Phased Development

A high-fidelity Android UI implementation based on custom OS designs, developed using **Jetpack Compose**. This project focuses on the UI/UX layer, featuring modular components, custom shapes, and a unique design system.

## 📱 Project Overview

Astrid OS UI is a multi-phase UI development project that recreates a modern, stylized Android skin. The development is divided into distinct phases, each focusing on a key system surface.

### Phase 1: Control Panel
The Control Panel is a centralized hub for system toggles and quick settings.
- **Key Features**: 
  - Modular `ControlTile` components for connectivity.
  - Custom vertical `ControlSlider` for brightness and volume with orange accents.
  - Integrated Media Player widget with playback controls.
  - Status header with a bold-italicized clock.

### Phase 2: Home Page
The primary interface featuring a vertical layout and unique widget styling.
- **Key Features**:
  - **Vertical Clock**: Large, bold-italicized digits arranged vertically.
  - **Jagged Character Card**: A custom-shaped surface with irregular rounded corners.
  - **App Widgets**: Pill-shaped side containers and a central "Heart" action card.
  - **Persistent Now Playing**: A wide pill-shaped bar with album art and playback controls.
  - **Translucent Dock**: A bottom navigation dock with styled app shortcuts.

### Phase 3: Always-On Display (AOD)
A minimalist, OLED-friendly screen for time and notifications.
- **Key Features**:
  - **Fluid Graphic**: A custom-drawn `GenericShape` blob using quadratic Bezier curves.
  - **Minimalist Clock**: Centered bold-italic time display.
  - **Status Indicators**: Battery, notifications (with badges), and peripheral status.
  - **AOD Music Info**: Non-intrusive track information at the bottom.

## 🛠 Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Design System**: Material 3 (Customized)
- **Icons**: Material Symbols / Rounded Icons

## 📂 Project Structure

- `ui/`: Contains all screen implementations (`HomeScreen.kt`, `ControlPanelScreen.kt`, `AODScreen.kt`).
- `ui/theme/`: Custom design tokens including `Color.kt`, `Type.kt`, and `Theme.kt`.
- `MainActivity.kt`: Entry point used to navigate or toggle between different UI phases.

## 🚀 Getting Started

1. Clone the repository.
2. Open the project in **Android Studio Iguana** or newer.
3. Sync with Gradle.
4. Run the app on an emulator or physical device.

*Note: Currently, screens are toggled manually in `MainActivity.kt` for demonstration purposes.*

---
*Developed as part of the Astrid OS Phased UI Development Prompt.*

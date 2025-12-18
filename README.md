# JavaFX Gomoku (Five-in-a-Row)

A professional implementation of the classic board game **Gomoku** (Five-in-a-Row), built with **JavaFX**. This project demonstrates advanced GUI development techniques, strict adherence to the **MVC (Model-View-Controller)** design pattern, and efficient game logic algorithms.

It features a unique **"Blindfold Mode"** to challenge players' memory and spatial reasoning.

## 📸 Screenshots

### Game Modes & Mechanics
<p align="center">
  <img src="screenshots/main_game.png" alt="Main Game Interface" width="45%" />
  <img src="screenshots/blind_mode.png" alt="Blind Mode - Invisible Pieces" width="45%" />
</p>

> **Blind Mode Logic**: The **"Blindfold"** toggle hides the pieces (Right image) while the game state is preserved in the Model. The move counters on the right panel confirm the game is progressing.

<p align="center">
  <img src="screenshots/peek_in_blind_mode.png" alt="Peeking in Blind Mode" width="80%" />
</p>

> **Peek Mechanic**: As shown above, players can consume a "Peek Count" (via the **"View"** button) to briefly reveal the board state for strategic planning.

### Game Over States
<p align="center">
  <img src="screenshots/win_screen.png" alt="Victory Screen" width="45%" />
  <img src="screenshots/draw_screen.png" alt="Draw Screen" width="45%" />
</p>

## 🛠 Technical Stack

*   **Core**: Java 17+, JDK
*   **GUI Framework**: JavaFX (Canvas API for high-performance rendering)
*   **Styling**: Custom CSS & JavaFX Layouts
*   **Architecture**: MVC (Model-View-Controller) Pattern
*   **Build Tool**: Maven

## 🏗 Design Pattern: MVC Architecture

This project is strictly structured around the **Model-View-Controller** pattern to ensure code maintainability and separation of concerns:

### 1. Model (Data & State)
*   **Files**: `Stat.java`, `Pieces.java`
*   **Responsibility**: Holds the single source of truth for the game state.
    *   `int[][] chessboard_loc`: The 15x15 integer array storing piece positions (0=Empty, 1=White, 2=Black).
    *   `Stat.orderOfPieces`: A **Stack** data structure recording move history to support **Undo/Redo** operations ($O(1)$ complexity).
    *   Game configuration (Timer settings, Peek counts).

### 2. View (UI & Rendering)
*   **Files**: `GUI.java`, `Chessboard.java`
*   **Responsibility**: 
    *   `Chessboard.java`: Extends `Canvas`. It observes the Model and renders the board. In **Blind Mode**, it conditionally skips the rendering loop for pieces based on the `Stat.isVisible` flag, effectively "hiding" the game state from the user without altering logic.
    *   `GUI.java`: Manages the layout (`BorderPane`, `VBox`), control buttons, and dynamic text binding (e.g., binding Timer labels to Model properties).

### 3. Controller (Logic & Interaction)
*   **Files**: `Gamefuction.java`
*   **Responsibility**: Acts as the bridge.
    *   **Input Handling**: Converts raw MouseEvent coordinates (X, Y) into logical Grid coordinates (Row, Col).
    *   **Rule Enforcement**: Validates moves (e.g., preventing placement on occupied spots) and triggers Win Checks.
    *   **State Management**: Handles toggling of Blind Mode, resetting the game, and managing the "Peek" mechanic.

## 🧠 Core Algorithms

### 1. Win Condition Check (Directional Scanning)
The game utilizes an optimized **Directional Scanning Algorithm** to detect a win condition in real-time ($O(1)$ relative to board size per move).
*   Upon every move, the system scans four axes from the last placed piece: **Horizontal**, **Vertical**, **Main Diagonal**, and **Anti-Diagonal**.
*   It utilizes a **Sliding Window** approach (counting consecutive pieces) to determine if the count reaches 5. If so, the game loop terminates.

### 2. Blind Mode Implementation
*   **Concept**: A memory challenge where pieces are placed logically but not rendered visually.
*   **Algorithm**: 
    *   The `draw()` method in `Chessboard` checks the `Stat.isVisible` boolean.
    *   If `false`, it bypasses the piece rendering block.
    *   **Peek Mechanism**: Players have a limited counter (e.g., 3 peeks). Clicking "View" temporarily flips `isVisible` to `true`, triggers a re-draw, and decrements the counter.

## 🚀 Features

*   **PvP Local Gameplay**: Smooth turn-based logic.
*   **Blindfold Mode**: Hide pieces to play by memory.
*   **Undo/Redo System**: Stack-based history allows full game traversal.
*   **Game Timer**: Integrated countdown timer for competitive play.
*   **Move History**: Real-time tracking of total moves for black and white players.

## 📦 How to Run

1.  **Clone the repository**
    ```bash
    git clone https://github.com/RicharMd/JavaFX-Gomoku-MVC.git
    ```
2.  **Open in IDE** (IntelliJ IDEA recommended)
3.  **Run** the `Main.java` class.

## 👨‍💻 Author

Developed to demonstrate proficiency in **Java GUI Development**, **Object-Oriented Design**, and **Algorithm Implementation**.

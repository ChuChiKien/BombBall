# BombBall (BombIT)

BombBall is a local 2-player competitive desktop game that merges classic Bomberman mechanics with a football theme. Players control legendary athletes (Cristiano Ronaldo or Lionel Messi) to place football bombs, clear obstacles, gather power-ups, and defeat their opponent within a timed match.

## Technologies Used
- **Language**: Java SE (JDK 17+)
- **Graphics/GUI**: Java Swing & AWT (`Graphics2D` for custom sprite rendering, custom UI panels)
- **Audio Engine**: Java Sound API (`javax.sound.sampled` for background music and sound effects)
- **Design Pattern**: Single-thread Game Loop pattern (~60 Frames Per Second)

---

## System Architecture & Workflow

The application is structured around a central game loop executing on a dedicated background thread.

### System Flow Diagram
```
  [User Input] (Keyboard / Mouse)
         │
         ▼
 ┌───────────────┐
 │  KeyHandler   │ ◄─── Listener
 │  MouseAdapter │
 └───────┬───────┘
         │ Updates State
         ▼
 ┌───────────────┐                  ┌──────────────────┐
 │  GameScreen   │ ─── Updates ───► │   NhanVat (P1)   │
 │ (Runnable/Loop│                  │   NhanVat (P2)   │ ◄── CollisionChecker
 └───────┬───────┘                  │ bgManager (Map)  │
         │                          └────────┬─────────┘
         │ repaints                          │
         ▼                                   │ Draws Sprites
 ┌───────────────┐                           │
 │  Graphics2D   │ ◄─────────────────────────┘
 │  DrawMenu     │
 └───────────────┘
```

### Module Responsibilities
1. **`FrameScreen`**: The entry point. Initializes the `JFrame` window and registers the gameplay panel.
2. **`GameScreen`**: Inherits from `JPanel` and implements `Runnable`. It hosts the primary game loop that controls the FPS tick-rate, updating entity logic and rendering them onto the screen.
3. **`KeyHandler` & `MouseAdapter`**: Intercept keyboard and mouse events to navigate menus, select characters, control player movement, and drop bombs.
4. **`CollisionChecker`**: Handles Axis-Aligned Bounding Box (AABB) intersection checks between players, soccer bomb explosions, and tile walls.
5. **`DrawMenu`**: Manages visual layouts for game states outside primary play (Main Menu, Character Info / Tutorial, Pause, and End screens).
6. **`bgManager`**: Parses configuration files (e.g., `map1.txt`, `map_item1.txt`) to dynamically load terrain assets and breakable block obstacles.

---

## Installation & Running

### Prerequisites
Make sure you have Java Development Kit (JDK 17 or higher) installed and configured in your system environment variable `PATH`.

### Quick Start
To launch the game immediately, run the script provided in the root directory:
```powershell
.\run.bat
```

### Manual Compilation & Execution
If you wish to compile the project from the source files manually:

1. **Compile**:
   ```powershell
   javac --module-path "out/production/BombIT" --patch-module BombIT=res -d out/production/BombIT src/main/*.java src/bg/*.java src/tool/*.java
   ```
2. **Execute**:
   ```powershell
   java --module-path "out/production/BombIT" --patch-module BombIT=res -m BombIT/main.FrameScreen
   ```

---

## Demo Showcase

https://youtu.be/QXyc-6_93aY?si=aqxbQY4ryX2bdiLz

## Current Limitations & Future Improvements

### Limitations
- **Local Multiplayer Only**: The game relies on a single keyboard setup for both players, restricting Remote or Network multiplayer.
- **Fixed Window Size**: The game operates at a hardcoded layout grid, lacking support for fluid screen scaling or fullscreen display resolutions.
- **No AI Opponent**: There is no Single-player mode with artificial intelligence (bots); gameplay is exclusively designed for 1v1 local human interactions.

### Future Improvements
- **Networking Support**: Implementing Socket-based multiplayer to allow games over LAN or Internet.
- **Dynamic Settings Options**: Adding volume sliders, screen-resolution adjusters, and keybinding customizers.
- **Single Player Engine**: Developing a pathfinding-based AI (like A* algorithm) to enable Solo match capabilities.

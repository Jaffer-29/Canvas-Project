# Paint Canvas

![Java 8+](https://img.shields.io/badge/Java-8%2B-E76F00) ![Swing](https://img.shields.io/badge/GUI-Swing-0284C7) ![Data structure](https://img.shields.io/badge/Data%20structure-Stack-D97706)

A small paint app in Java Swing. Draw with the mouse, undo your mistakes and save the drawing as a picture.

![Paint Canvas window](docs/Screenshots/Paint%20Canvas.png)

## Features

- **Brush** in any color, from size 2 to 40
- **Eraser** that gives you your last color back when you turn it off
- **Undo and redo** for every line
- **Save as PNG**, with a window to choose the name and folder
- **Reset**, which asks first
- **Music** while you draw (optional)

| Shortcut | Action |
|---|---|
| `Ctrl+Z` / `Ctrl+Y` | Undo / Redo |
| `Ctrl+S` | Save |

## How drawing works

The app doesn't only paint pixels. It remembers every line, so it can draw the picture again at any time.

1. Pressing the mouse starts a new line.
2. Moving it adds points. Each point stores its position, color and brush size.
3. Letting go puts the finished line on a **stack**.
4. Undo moves the top line to a second stack, and redo moves it back.

![What happens when you draw a line](docs/UML%20Diagrams/Drawing%20SD.png)

## Run

You need JDK 8 or newer.

```bash
git clone https://github.com/Jaffer-29/Canvas-Project.git
cd Canvas-Project
javac -encoding UTF-8 src/*.java
java -cp src RunFrame
```

**For music,** put a file named `Paint Song.wav` in the main folder. A Music button will then appear.

## Code structure

| File | Job |
|---|---|
| [`RunFrame.java`](src/RunFrame.java) | Starts the app |
| [`PaintGUI.java`](src/PaintGUI.java) | The window, buttons and saving |
| [`Canvas.java`](src/Canvas.java) | Mouse drawing, undo and redo |
| [`ColorPoints.java`](src/ColorPoints.java) | One point of a line |
| [`MusicPlayer.java`](src/MusicPlayer.java) | Background music |

![Class diagram](docs/UML%20Diagrams/Class%20Diagram.png)

## Credits

By **Muhammad Jaffer**, BS Computer Science, COMSATS University Islamabad, Abbottabad Campus.

Started from the [Java Paint](https://github.com/curadProgrammer/Java-Paint) tutorial by curadProgrammer ([video](https://www.youtube.com/watch?v=vcgeCYKdyC4)), then extended.

# Paint Canvas

![Java 8+](https://img.shields.io/badge/Java-8%2B-E76F00) ![Swing](https://img.shields.io/badge/GUI-Swing-0284C7) ![Data structure](https://img.shields.io/badge/Data%20structure-Stack-D97706)

A desktop paint app in Java Swing. It remembers every line you draw, so you can undo, redo and save your drawing as a picture.

![Paint Canvas window](docs/Screenshots/Paint%20Canvas.png)

## Features

| Tool | What it does |
|---|---|
| **Brush** | Draws smooth lines in any color, from size 2 to 40 |
| **Eraser** | Erases, then gives you your last color back |
| **Undo / Redo** | Takes back or restores one line at a time (`Ctrl+Z` / `Ctrl+Y`) |
| **Save** | Saves a PNG with the name you type (`Ctrl+S`) |
| **Reset** | Clears the page, but asks first |
| **Music** | Plays a song while you draw (optional) |

| Choosing a color | Saving a drawing |
|---|---|
| ![Color window](docs/Screenshots/Choose%20Color.png) | ![Save window](docs/Screenshots/Save%20Window.png) |

## How it works

Each line is a list of points, and each point stores its position, color and brush size. Finished lines go on a **stack**, so the last line drawn is the first one undone.

| Action | Lines on the canvas | Undone lines |
|---|---|---|
| Draw a red line | red | |
| Draw a blue line | red, blue | |
| Undo | red | blue |
| Redo | red, blue | |
| Undo, then draw a green line | red, green | |

In the last row, drawing something new clears the undone lines, so blue can't come back.

To save, the app draws the same lines again, this time into an image file.

## Diagrams

**Drawing a line, then undoing it**

![Drawing sequence diagram](docs/UML%20Diagrams/Drawing%20SD.png)

**Classes**

![Class diagram](docs/UML%20Diagrams/Class%20Diagram.png)

## Run

You need JDK 8 or newer.

```bash
git clone https://github.com/Jaffer-29/Canvas-Project.git
cd Canvas-Project
javac -encoding UTF-8 src/*.java
java -cp src RunFrame
```

**For music,** put a file named `Paint Song.wav` in the main folder. A Music button will then appear. It turns blue while the song plays:

![Music button turned on](docs/Screenshots/Music%20On.png)

## What I added

This project started from the [Java Paint](https://github.com/curadProgrammer/Java-Paint) tutorial by curadProgrammer ([video](https://www.youtube.com/watch?v=vcgeCYKdyC4)), which has freehand drawing, a color picker and reset. On top of that, this version has:

- a brush size slider and an eraser
- undo and redo with two stacks
- saving drawings as PNG
- background music
- smooth, round lines

## Author

**Muhammad Jaffer**, BS Computer Science, COMSATS University Islamabad, Abbottabad Campus

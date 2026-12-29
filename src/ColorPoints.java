import java.awt.Color;

// One point of a line, with the color and brush size it was drawn with.
public class ColorPoints {

    private final int x, y;
    private final Color color;
    private final int size;

    ColorPoints(int x, int y, Color color, int size) {
        this.x = x;
        this.y = y;
        this.color = color;
        this.size = size;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Color getColor() {
        return color;
    }

    public int getSize() {
        return size;
    }
}

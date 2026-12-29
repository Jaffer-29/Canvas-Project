import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Path2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

// The white drawing area. Every line is stored as a list of points, so it can be drawn again.
public class Canvas extends JPanel {

    private final Stack<List<ColorPoints>> allPaths = new Stack<>();
    private final Stack<List<ColorPoints>> undonePaths = new Stack<>();
    private List<ColorPoints> currentPath;  // the line being drawn now, or null

    private Color color = Color.BLACK;
    private int brushSize = 8;

    public Canvas(int width, int height) {
        setPreferredSize(new Dimension(width, height));
        setBackground(Color.WHITE);
        setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));

        MouseAdapter mouse = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (SwingUtilities.isLeftMouseButton(e)) {
                    currentPath = new ArrayList<>();
                    addPoint(e);
                }
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                if (currentPath != null) {
                    addPoint(e);
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (currentPath != null && SwingUtilities.isLeftMouseButton(e)) {
                    allPaths.push(currentPath);
                    undonePaths.clear();
                    currentPath = null;
                }
            }
        };
        addMouseListener(mouse);
        addMouseMotionListener(mouse);
    }

    private void addPoint(MouseEvent e) {
        currentPath.add(new ColorPoints(e.getX(), e.getY(), color, brushSize));
        repaint();
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public void setBrushSize(int size) {
        brushSize = size;
    }

    public void undo() {
        if (currentPath == null && !allPaths.isEmpty()) {
            undonePaths.push(allPaths.pop());
            repaint();
        }
    }

    public void redo() {
        if (currentPath == null && !undonePaths.isEmpty()) {
            allPaths.push(undonePaths.pop());
            repaint();
        }
    }

    public void resetCanvas() {
        allPaths.clear();
        undonePaths.clear();
        currentPath = null;
        repaint();
    }

    // Copies the drawing into a picture that can be saved.
    public BufferedImage getImage() {
        BufferedImage image = new BufferedImage(getWidth(), getHeight(), BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();
        paintComponent(g);
        g.dispose();
        return image;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        for (List<ColorPoints> path : allPaths) {
            drawPath(g2d, path);
        }
        if (currentPath != null) {
            drawPath(g2d, currentPath);
        }
    }

    private void drawPath(Graphics2D g2d, List<ColorPoints> path) {
        ColorPoints first = path.get(0);
        int size = first.getSize();
        g2d.setColor(first.getColor());

        if (path.size() == 1) {     // a single click makes a dot
            g2d.fillOval(first.getX() - size / 2, first.getY() - size / 2, size, size);
            return;
        }
        Path2D line = new Path2D.Double();
        line.moveTo(first.getX(), first.getY());
        for (ColorPoints point : path) {
            line.lineTo(point.getX(), point.getY());
        }
        g2d.setStroke(new BasicStroke(size, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2d.draw(line);
    }
}

import javax.swing.SwingUtilities;

public class RunFrame {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PaintGUI().setVisible(true));
    }
}

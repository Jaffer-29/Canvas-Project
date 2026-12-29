import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;

public class PaintGUI extends JFrame {

    private static final Color BAR_COLOR = new Color(104, 127, 139);
    private static final Color BUTTON_COLOR = new Color(225, 230, 233);
    private static final File SONG = new File("Paint Song.wav");

    private final Canvas canvas = new Canvas(860, 540);
    private Color brushColor = Color.BLACK;

    PaintGUI() {
        setTitle("Paint Canvas");
        setIconImage(new ImageIcon(getClass().getResource("/BrushIcon.png")).getImage());
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        add(makeToolBar(), BorderLayout.NORTH);
        add(canvas, BorderLayout.CENTER);
        addShortcut(KeyEvent.VK_Z, canvas::undo);
        addShortcut(KeyEvent.VK_Y, canvas::redo);
        addShortcut(KeyEvent.VK_S, this::saveDrawing);

        pack();
        setResizable(false);
        setLocationRelativeTo(null);
    }

    private JPanel makeToolBar() {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 10));
        bar.setBackground(BAR_COLOR);

        JButton colorButton = new JButton("Color");
        JToggleButton eraser = new JToggleButton("Eraser");
        style(colorButton, brushColor);
        style(eraser, BUTTON_COLOR);

        colorButton.addActionListener(e -> {
            Color picked = JColorChooser.showDialog(this, "Choose a color", brushColor);
            if (picked != null) {           // null means Cancel
                brushColor = picked;
                style(colorButton, picked);
                eraser.setSelected(false);
                canvas.setColor(picked);
            }
        });
        // The eraser is a white brush. Turning it off brings back the last color.
        eraser.addActionListener(e -> canvas.setColor(eraser.isSelected() ? Color.WHITE : brushColor));

        JLabel sizeLabel = new JLabel("Size 8");
        sizeLabel.setForeground(Color.WHITE);
        sizeLabel.setFont(new Font("Roboto", Font.BOLD, 12));
        sizeLabel.setPreferredSize(new Dimension(48, 20));
        JSlider slider = new JSlider(2, 40, 8);
        slider.setOpaque(false);
        slider.setFocusable(false);
        slider.setPreferredSize(new Dimension(130, 24));
        slider.addChangeListener(e -> {
            canvas.setBrushSize(slider.getValue());
            sizeLabel.setText("Size " + slider.getValue());
        });

        bar.add(colorButton);
        bar.add(eraser);
        bar.add(slider);
        bar.add(sizeLabel);
        bar.add(makeButton("Undo", canvas::undo));
        bar.add(makeButton("Redo", canvas::redo));
        bar.add(makeButton("Save", this::saveDrawing));
        JButton reset = makeButton("Reset", this::reset);
        style(reset, new Color(186, 104, 104));
        bar.add(reset);
        if (SONG.exists()) {
            bar.add(makeMusicButton());
        }
        return bar;
    }

    private JButton makeButton(String text, Runnable action) {
        JButton button = new JButton(text);
        style(button, BUTTON_COLOR);
        button.addActionListener(e -> action.run());
        return button;
    }

    private void style(AbstractButton button, Color background) {
        int brightness = (background.getRed() + background.getGreen() + background.getBlue()) / 3;
        button.setBackground(background);
        button.setForeground(brightness < 128 ? Color.WHITE : Color.BLACK);
        button.setFont(new Font("Roboto", Font.BOLD, 12));
        button.setFocusable(false);
    }

    private void addShortcut(int key, Runnable action) {
        KeyStroke keys = KeyStroke.getKeyStroke(key, InputEvent.CTRL_DOWN_MASK);
        getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(keys, keys);
        getRootPane().getActionMap().put(keys, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                action.run();
            }
        });
    }

    private void reset() {
        int answer = JOptionPane.showConfirmDialog(this, "Clear the whole drawing?",
                "Reset", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (answer == JOptionPane.YES_OPTION) {
            canvas.resetCanvas();
        }
    }

    // Opens a window to choose the name, then saves the drawing as a PNG picture.
    private void saveDrawing() {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File("My Drawing.png"));
        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        File file = chooser.getSelectedFile();
        if (!file.getName().toLowerCase().endsWith(".png")) {
            file = new File(file.getPath() + ".png");
        }
        if (file.exists()) {
            int answer = JOptionPane.showConfirmDialog(this, file.getName() + " already exists. Replace it?",
                    "Save", JOptionPane.YES_NO_OPTION);
            if (answer != JOptionPane.YES_OPTION) {
                return;
            }
        }
        try {
            ImageIO.write(canvas.getImage(), "png", file);
        } catch (IOException e) {
            showError("Could not save " + file.getName());
        }
    }

    private JToggleButton makeMusicButton() {
        MusicPlayer player = new MusicPlayer(SONG);
        JToggleButton music = new JToggleButton("Music");
        style(music, BUTTON_COLOR);
        music.addActionListener(e -> {
            if (!music.isSelected()) {
                player.stop();
                return;
            }
            music.setEnabled(false);
            // A big song takes time to load, so it loads in the background.
            new SwingWorker<Void, Void>() {
                @Override
                protected Void doInBackground() throws Exception {
                    player.play();
                    return null;
                }

                @Override
                protected void done() {
                    music.setEnabled(true);
                    try {
                        get();
                    } catch (Exception ex) {
                        music.setSelected(false);
                        showError("Could not play " + SONG.getName());
                    }
                }
            }.execute();
        });
        return music;
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Paint Canvas", JOptionPane.ERROR_MESSAGE);
    }
}

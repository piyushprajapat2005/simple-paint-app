import java.awt.*;
import java.awt.event.*;

public class PaintApp extends Frame {

    // Current mouse position
    int x1, y1, x2, y2;

    // Selected drawing color
    Color currentColor = Color.BLACK;

    // Offscreen buffer that permanently stores everything drawn so far.
    // Without this, any repaint (resize, minimize/restore, window overlap)
    // would erase the drawing, since paint() only redraws the toolbar line.
    Image buffer;
    Graphics bufferGraphics;

    public PaintApp() {

        // Frame title
        setTitle("Simple Paint App");

        // Frame size
        setSize(900, 600);

        // Background color
        setBackground(Color.WHITE);

        // Remove default layout
        setLayout(null);

        // ===== Buttons =====

        Button red = new Button("Red");
        red.setBounds(20, 50, 60, 30);
        add(red);

        Button blue = new Button("Blue");
        blue.setBounds(90, 50, 60, 30);
        add(blue);

        Button green = new Button("Green");
        green.setBounds(160, 50, 60, 30);
        add(green);

        Button black = new Button("Black");
        black.setBounds(230, 50, 60, 30);
        add(black);

        Button clear = new Button("Clear");
        clear.setBounds(300, 50, 80, 30);
        add(clear);

        Label title = new Label("Draw using mouse");
        title.setBounds(420, 50, 200, 30);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        add(title);

        // ===== Button Events =====

        red.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                currentColor = Color.RED;
            }
        });

        blue.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                currentColor = Color.BLUE;
            }
        });

        green.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                currentColor = Color.GREEN;
            }
        });

        black.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                currentColor = Color.BLACK;
            }
        });

        clear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                // Wipe the buffer back to a blank white canvas, then repaint
                if (bufferGraphics != null) {
                    bufferGraphics.setColor(Color.WHITE);
                    bufferGraphics.fillRect(0, 0, getWidth(), getHeight());
                }
                repaint();
            }
        });

        // ===== Mouse Events =====

        addMouseMotionListener(new MouseMotionAdapter() {

            // When mouse is dragged
            public void mouseDragged(MouseEvent e) {

                // Previous point
                x1 = x2;
                y1 = y2;

                // New point
                x2 = e.getX();
                y2 = e.getY();

                // Draw onto the persistent buffer (not directly onto the
                // screen) so the stroke survives future repaints.
                if (bufferGraphics != null) {
                    bufferGraphics.setColor(currentColor);
                    bufferGraphics.drawLine(x1, y1, x2, y2);
                }

                // Trigger a repaint so the updated buffer is shown on screen
                repaint();
            }
        });

        // Store starting point when mouse pressed
        addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                x2 = e.getX();
                y2 = e.getY();
            }
        });

        // ===== Window Closing =====

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        // Resize the buffer whenever the frame's size changes (including
        // maximize), so drawing isn't clipped to the original window size.
        addComponentListener(new ComponentAdapter() {
            public void componentResized(ComponentEvent e) {
                resizeBuffer();
            }
        });

        setVisible(true);

        // Create the offscreen buffer now that the frame has a real size.
        resizeBuffer();
    }

    // Creates (or recreates) the buffer to match the current window size,
    // copying over whatever was already drawn so resizing doesn't lose work.
    private void resizeBuffer() {
        int w = Math.max(1, getWidth());
        int h = Math.max(1, getHeight());

        Image newBuffer = createImage(w, h);
        Graphics newBufferGraphics = newBuffer.getGraphics();

        // Start with a white canvas
        newBufferGraphics.setColor(Color.WHITE);
        newBufferGraphics.fillRect(0, 0, w, h);

        // Copy over the previous drawing, if any
        if (buffer != null) {
            newBufferGraphics.drawImage(buffer, 0, 0, this);
        }

        buffer = newBuffer;
        bufferGraphics = newBufferGraphics;

        repaint();
    }

    // Redraws everything: the buffered drawing plus the toolbar line
    public void paint(Graphics g) {

        // Blit the persistent buffer (all strokes drawn so far) to the screen
        if (buffer != null) {
            g.drawImage(buffer, 0, 0, this);
        }

        // Draw toolbar line
        g.setColor(Color.GRAY);
        g.drawLine(0, 100, getWidth(), 100);
    }

    // Avoid the default AWT behavior of clearing the background before
    // paint() is called, which causes visible flicker.
    @Override
    public void update(Graphics g) {
        paint(g);
    }

    public static void main(String[] args) {

        new PaintApp();
    }
}
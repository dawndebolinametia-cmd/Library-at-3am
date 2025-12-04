import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class RainySkyAnimation extends JPanel implements Runnable {
    private final int NUM_RAINDROPS = 100;
    private int[][] raindrops;
    private Random rand = new Random();
    private float hue = 0.55f; // starting hue for stormy blue

    public RainySkyAnimation() {
        raindrops = new int[NUM_RAINDROPS][2];
        for (int i = 0; i < NUM_RAINDROPS; i++) {
            raindrops[i][0] = rand.nextInt(800); // x
            raindrops[i][1] = rand.nextInt(600); // y
        }
        new Thread(this).start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        // Gradient sky
        Color topColor = Color.getHSBColor(hue, 0.6f, 0.3f); // dark bluish
        Color bottomColor = Color.getHSBColor(hue, 0.6f, 0.6f); // lighter bluish
        GradientPaint sky = new GradientPaint(0, 0, topColor, 0, getHeight(), bottomColor);
        g2d.setPaint(sky);
        g2d.fillRect(0, 0, getWidth(), getHeight());

        // Draw raindrops
        g2d.setColor(new Color(173, 216, 230, 180)); // light blue with transparency
        for (int i = 0; i < NUM_RAINDROPS; i++) {
            g2d.drawLine(raindrops[i][0], raindrops[i][1], raindrops[i][0], raindrops[i][1] + 10);
        }
    }

    @Override
    public void run() {
        while (true) {
            hue += 0.0005f; // slowly shift the gradient
            if (hue > 0.65f) hue = 0.55f;

            for (int i = 0; i < NUM_RAINDROPS; i++) {
                raindrops[i][1] += 5; // fall speed
                if (raindrops[i][1] > getHeight()) {
                    raindrops[i][1] = 0;
                    raindrops[i][0] = rand.nextInt(getWidth());
                }
            }
            repaint();
            try { Thread.sleep(50); } catch (InterruptedException e) { e.printStackTrace(); }
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Rainy Gradient Sky");
        RainySkyAnimation panel = new RainySkyAnimation();
        frame.add(panel);
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

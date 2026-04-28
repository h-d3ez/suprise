import javax.swing.*;
import java.awt.*;

public class HeartText extends JPanel {
    private float offset = 0;

    public HeartText() {
        // Timer to create the animation effect
        Timer timer = new Timer(50, e -> {
            offset += 0.2; // Speed of the flow
            repaint();
        });
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        int width = getWidth();
        int height = getHeight();

        g2d.setColor(Color.BLACK);
        g2d.fillRect(0, 0, width, height);

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setColor(Color.RED);
        g2d.setFont(new Font("Serif", Font.BOLD, 20));

        String text = "I LOVE YOU LIQAH   ";
        int textLen = text.length();

        int totalCharacters = 64; 
        // Pulsating effect factor
        double pulse = 15 + Math.sin(offset * 0.5) * 2;

        for (int i = 0; i < totalCharacters; i++) {
            double t = (i * 2 * Math.PI) / totalCharacters;
            double x = 16 * Math.pow(Math.sin(t), 3);
            double y = 13 * Math.cos(t) - 5 * Math.cos(2 * t) - 2 * Math.cos(3 * t) - Math.cos(4 * t);

            int drawX = (int) (width / 2 + x * pulse);
            int drawY = (int) (height / 2 - y * pulse);

            // Use offset to make characters "move" around the heart
            int charIndex = (int) (i + offset) % textLen;
            if (charIndex < 0) charIndex += textLen;
            
            g2d.drawString(String.valueOf(text.charAt(charIndex)), drawX, drawY);
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Heart Text");
        HeartText panel = new HeartText();
        frame.add(panel);
        frame.setSize(600, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}

 
package week13;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;


public class MoveBallToClick extends JPanel {

    private int radius = 14;
    private int targetRadius = 5;
    private int speed = 4;

    private double ballX = -1;
    private double ballY = -1;
    private int targetX = -1;
    private int targetY = -1;

    private Timer timer;

    public MoveBallToClick() {
        setPreferredSize(new Dimension(700, 500));
        setBackground(Color.WHITE);

        timer = new Timer(15, e -> {
            double dx = targetX - ballX;
            double dy = targetY - ballY;
            double dist = Math.hypot(dx, dy);

            if (dist <= speed) {
                ballX = targetX;
                ballY = targetY;
                timer.stop();
            } else {
                double step = Math.min(speed, dist);
                ballX += (dx / dist) * step;
                ballY += (dy / dist) * step;
            }

            repaint();
        });

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                targetX = e.getX();
                targetY = e.getY();

                if (!timer.isRunning()) {
                    timer.start();
                }

                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (ballX == -1 || ballY == -1) {
            ballX = getWidth() / 2.0;
            ballY = getHeight() / 2.0;
        }

        if (targetX != -1 && targetY != -1) {
            g.setColor(Color.RED);
            g.fillOval(targetX - targetRadius,targetY - targetRadius, targetRadius * 2,targetRadius * 2);
        }

        g.setColor(Color.blue);
        g.fillOval((int) Math.round(ballX - radius),(int) Math.round(ballY - radius), radius * 2, radius * 2);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Move a Ball to the Clicked Point");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new MoveBallToClick());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
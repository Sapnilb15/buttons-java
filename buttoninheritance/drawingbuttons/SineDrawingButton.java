package buttoninheritance.drawingbuttons;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class SineDrawingButton extends ParentDrawingButton {
    public SineDrawingButton(String text) {
        super(text);
    }

    @Override
    protected void plotter(JFrame plotterFrame) {
        plotterFrame.add(new SineDrawer());
    }

    private static class SineDrawer extends JPanel implements ActionListener {
        private final Timer timer; // Timer to update the "x" coordinate
        private double angle = 0.0; // Start angle
        private final List<Point> points; // To store points of the sine curve

        public SineDrawer() {
            points = new ArrayList<>();
            // Set up the timer to call actionPerformed method every 10 milliseconds
            timer = new Timer(10, this);
            timer.start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.setColor(Color.BLUE);
            for (Point point : points) {
                g.fillOval(point.x, point.y, 4, 4); // Draw each point as a small circle
            }
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == timer) {
                // Increment the angle
                angle += 0.05; // Adjust increment for smooth plotting
                int x = (int) (angle * 100); // Scale the x-coordinate for visibility
                int y = (int) (100 - Math.sin(angle) * 100); // Calculate y for sine wave, centered properly

                points.add(new Point(x, y)); // Add the new point

                // Repaint the panel to update the curve
                repaint();

                // Stop plotting after one full period (2π radians)
                if (angle > 2 * Math.PI || x > getWidth()) {
                    timer.stop();
                }
            }
        }
    }
}

package buttoninheritance.drawingbuttons;

import buttoninheritance.ButtonUI;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public abstract class ParentDrawingButton extends ButtonUI implements ActionListener {

    public ParentDrawingButton(String text) {
        super(text);
        addActionListener(this);
    }

    // Abstract method to be implemented by subclasses
    protected void plotter(JFrame plotterFrame){}

    // Launch the plotter window when the button is clicked.
    @Override
    public void actionPerformed(ActionEvent e) {
        JFrame plotterFrame = new JFrame("Plotter Window");
        plotterFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        plotter(plotterFrame);
        plotterFrame.setSize(630, 250);
        plotterFrame.setLocationRelativeTo(null);
        plotterFrame.setVisible(true);
    }
}

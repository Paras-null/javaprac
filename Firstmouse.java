import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

public class Firstmouse implements MouseListener, MouseMotionListener {
    JFrame f;
    JLabel l1, l2;

    Firstmouse() {
        f = new JFrame();
        f.setSize(500, 500);
        f.setLayout(new FlowLayout());
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.addMouseListener(this);
        f.addMouseMotionListener(this);

        l1 = new JLabel();
        f.add(l1);

        l2 = new JLabel();
        f.add(l2);

        f.setVisible(true);
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        l1.setText("Mouse entered");
    }

    @Override
    public void mouseExited(MouseEvent e) {
        l1.setText("Mouse exited");
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        l2.setText("X: " + e.getX() + ", Y: " + e.getY());
    }

    public void mousePressed(MouseEvent e) {}
    public void mouseClicked(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
    public void mouseDragged(MouseEvent e) {}

    public static void main(String[] args) {
        new Firstmouse();
    }
}
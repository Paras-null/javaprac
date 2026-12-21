import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

public class Colorchange implements ActionListener {
    JFrame f;
    JTextField t;
    JButton b;

    public Colorchange() {
    f=new JFrame();
    f.setSize(500,500);
    f.setLayout(new FlowLayout());
    f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    t=new JTextField(15);
    f.add(t);
    t.addActionListener(this);

    b=new JButton("click here");
    f.add(b);
    b.addActionListener(this);

    f.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==t){
Font fnt=new Font("Arial",Font.BOLD,30);
t.setFont(fnt);
t.setBackground(Color.RED);
        }
        else if(e.getSource()==b){
t.setForeground(Color.YELLOW);
b.setBackground(Color.GREEN);
f.getContentPane().setBackground(Color.BLUE);
    }
}

    public static void main(String[] args) {
        new Colorchange();
    }

}
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
public class Colorchange implements ActionListener {
    JFrame f;
    JTextField t;
    JButton b;

    Colorchange(){
    f=new JFrame();
    f.setSize(500,500);
    f.setVisible(true);
    f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    f.setLayout(new FlowLayout());

    t=new JTextField(10);
    f.add(t);

    b=new JButton("click here");
    f.add(b);
    b.addActionListener(this);
    }


    public void actionPerformed(ActionEvent e){
        Font fnt=new Font("Arial", Font.BOLD,20);
        t.setFont(fnt);
        t.setBackground(Color.GREEN);
        t.setForeground(Color.RED);
        f.getContentPane().setBackground(Color.BLUE);
    }


    public static void main(String[]args){
        new Colorchange();
    }
}

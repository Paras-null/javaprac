import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
public class Uppercase implements ActionListener {
    JFrame f;
    JTextField t;
    JButton b;

    Uppercase(){
        f=new JFrame();
        f.setSize(500,500);
        f.setVisible(true);
        f.setLayout(new FlowLayout());
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        t=new JTextField(15);
        f.add(t);
        b=new JButton("click here");
        f.add(b);
        b.addActionListener(this);
    }
public void actionPerformed(ActionEvent e){
    String s=t.getText();
    t.setText(s.toUpperCase());
    
}

public static void main(String []args)
{
    new Uppercase();
}
}

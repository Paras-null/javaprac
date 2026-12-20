import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
public class Example implements ActionListener{
    JFrame f;
    JTextField t;
    JButton b;

Example(){
    f=new JFrame();
    f.setSize(400,400);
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
System.out.println("button clicked");
}
public static void main(String []args){
    new Example();
}
}

import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
public class Plusminus implements ActionListener {
    JFrame f;
    JTextField t1,t2,t3;
    JButton b1,b2;

    Plusminus(){
f=new JFrame();
f.setSize(500,500);
f.setLayout(new FlowLayout());
f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

t1=new JTextField(15);
f.add(t1);

t2=new JTextField(15);
f.add(t2);

t3=new JTextField(15);
f.add(t3);
t3.setEditable(false);

b1=new JButton("add");
f.add(b1);
b1.addActionListener(this);

b2=new JButton("subtract");
f.add(b2);
b2.addActionListener(this);

f.setVisible(true);

    }
 @Override
public void actionPerformed(ActionEvent e){
int first=Integer.parseInt(t1.getText());
int second=Integer.parseInt(t2.getText());
if(e.getSource()==b1){
    t3.setText(""+ (first+second));
}
else if(e.getSource()==b2){
    t3.setText("" + (first-second));
}


}
public static void main(String []args){
    new Plusminus();
}
}

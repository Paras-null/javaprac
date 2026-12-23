
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
public class WorkingMenu2 extends JFrame implements ActionListener {
    JTextArea t;
    JMenuBar mb;
    JMenu menu;
    JMenuItem sa,cut,cp,paste,exit;

    public WorkingMenu2(){
        setSize(500,500);
        setLayout(new FlowLayout());
        t=new JTextArea(20,40);
        add(t);
        mb=new JMenuBar();
        setJMenuBar(mb);
        menu=new JMenu("menu");
        mb.add(menu);
        sa=new JMenuItem("select all");
        menu.add(sa);
        cut=new JMenuItem("cut");
        menu.add(cut);
        cp=new JMenuItem("copy");
        menu.add(cp);
        paste=new JMenuItem("paste");
        menu.add(paste);
        exit=new JMenuItem("exit");
        menu.add(exit);

        sa.addActionListener(this);
        cut.addActionListener(this);
        cp.addActionListener(this);
        paste.addActionListener(this);
        exit.addActionListener(this);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        
    }

    public void actionPerformed(ActionEvent e){
        Object input=e.getSource();
        if(input == sa){
            t.selectAll();
        }
        else if(input == cut){
            t.cut();
        }
        else if(input == cp){
            t.copy();
        }
        else if(input == paste){
            t.paste();
        }
        else{
            System.exit(0);
        }
    }
    public static void main(String []args){
        new WorkingMenu2();
    }
}
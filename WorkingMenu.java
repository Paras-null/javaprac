import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
public class WorkingMenu extends JFrame implements ActionListener {
    JTextArea t;
    JMenuBar mb;
    JMenu menu;
    JMenuItem sa,cut,cp,paste,exit;

    public WorkingMenu(){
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
        String choice=e.getActionCommand();
        switch(choice){
            case "select all":
                t.selectAll();
                break;

            case "copy":
                t.copy();
                break;

            case "cut":
                t.cut();
                break;

            case "paste":
                t.paste();
                break;

            default:
                System.exit(0);
                 }
    }
    public static void main(String []args){
        new WorkingMenu();
    }
}
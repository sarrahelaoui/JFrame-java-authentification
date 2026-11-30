package rappelpoo;

import java.awt.Button;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Panel;

 
public class mafenetre extends java.awt.Frame{
   
   
   public mafenetre(String title){
        super(title);
         
        this.setSize(new Dimension(500, 500));
        Panel panel1 = new Panel();        
        panel1.setSize(new Dimension(500, 500));
        panel1.setBackground(Color.DARK_GRAY);        
       
        Button b1  = new Button("Confirm");
       
        panel1.add(b1);
       
        this.add(panel1);
        this.setVisible(true);
        
        this.addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                System.exit(0);
            }
        }
        );
    }
   
   
    public static void main(String[] args) {
         new mafenetre("Home") ;
    }
   
}
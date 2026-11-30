/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rappelpoo;

import java.awt.Button;
import java.awt.Checkbox;
import java.awt.CheckboxGroup;
import java.awt.Choice;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.List;
import java.awt.Menu;
import java.awt.MenuBar;
import java.awt.MenuItem;
import java.awt.Panel;
import java.awt.TextField;

public class Frameexemple extends Frame {

    public Frameexemple(String title) {

        super(title);

        this.setSize(new Dimension(500, 500));
        this.setLayout(new GridLayout(6, 1));

        // MenuBar
        MenuBar mb = new MenuBar();

        Menu m = new Menu("Langages");

        MenuItem m1 = new MenuItem("Java");
        MenuItem m2 = new MenuItem("Python");
        MenuItem m3 = new MenuItem("C++");
        MenuItem m4 = new MenuItem("PHP");
        MenuItem m5 = new MenuItem("JavaScript");

        m.add(m1);
        m.add(m2);
        m.add(m3);
        m.add(m4);
        m.add(m5);

        mb.add(m);
        this.setMenuBar(mb);

      
        Panel etPanel = new Panel();
        etPanel.setLayout(new FlowLayout(FlowLayout.LEFT));

        Label l1 = new Label("Entrée");
        TextField tf = new TextField(15);

        etPanel.add(l1);
        etPanel.add(tf);

       
        Panel chPanel = new Panel();
        chPanel.setLayout(new FlowLayout(FlowLayout.LEFT));

        Label l2 = new Label("Choice");

        Choice ch = new Choice();
        ch.add("Solaris");
        ch.add("Unix");
        ch.add("Aix");

        chPanel.add(l2);
        chPanel.add(ch);

      
        Panel lstPanel = new Panel();
        lstPanel.setLayout(new FlowLayout(FlowLayout.LEFT));

        Label l3 = new Label("List");

        List lst = new List(3);
        lst.add("Solaris");
        lst.add("Unix");
        lst.add("Aix");

        lstPanel.add(l3);
        lstPanel.add(lst);

        // Panel 4 : Checkbox
        Panel cbPanel = new Panel();
        cbPanel.setLayout(new FlowLayout(FlowLayout.LEFT));

        Checkbox cb1 = new Checkbox("Solaris");
        Checkbox cb2 = new Checkbox("Unix");
        Checkbox cb3 = new Checkbox("Aix");

        cbPanel.add(cb1);
        cbPanel.add(cb2);
        cbPanel.add(cb3);

        Panel rbPanel = new Panel();
        rbPanel.setLayout(new FlowLayout(FlowLayout.LEFT));

        CheckboxGroup groupe = new CheckboxGroup();

        Checkbox rb1 = new Checkbox("Solaris", groupe, false);
        Checkbox rb2 = new Checkbox("Unix", groupe, false);
        Checkbox rb3 = new Checkbox("Aix", groupe, false);

        rbPanel.add(rb1);
        rbPanel.add(rb2);
        rbPanel.add(rb3);

        Panel btPanel = new Panel();
        btPanel.setLayout(new FlowLayout(FlowLayout.LEFT));

        Button b1 = new Button("OK");
        Button b2 = new Button("Cancel");

        btPanel.add(b1);
        btPanel.add(b2);

        this.add(etPanel);
        this.add(chPanel);
        this.add(lstPanel);
        this.add(cbPanel);
        this.add(rbPanel);
        this.add(btPanel);

        this.addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                System.exit(0);
            }
        });

        this.setVisible(true);
    }

    public static void main(String[] args) {
        new Frameexemple("Frame Example");
    }
}


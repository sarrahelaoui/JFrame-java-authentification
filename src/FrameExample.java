
import java.awt.*;
import java.awt.event.*;

public class FrameExample extends Frame {

    Panel tfPanel, chPanel, lstPanel;
    Panel cbPanel, rbPanel, btPanel;

    TextField tf;
    Choice ch;
    List lst;

    Checkbox cb1, cb2, cb3;
    Checkbox rb1, rb2, rb3;

    Button btOk, btCancel;

    public FrameExample() {

        setTitle("Frame Example");
        setSize(320, 460);
        setLayout(new GridLayout(6, 1, 5, 5));

        MenuBar mb = new MenuBar();
        Menu m = new Menu("Languages");

        m.add(new MenuItem("Français"));
        m.add(new MenuItem("Espagnol"));
        m.add(new MenuItem("Arabe"));

        mb.add(m);
        setMenuBar(mb);

        tfPanel = new Panel(new FlowLayout(FlowLayout.LEFT));
        tfPanel.add(new Label("TextField"));

        tf = new TextField("abcdefg", 12);
        tfPanel.add(tf);

        add(tfPanel);

        chPanel = new Panel(new FlowLayout(FlowLayout.LEFT));
        chPanel.add(new Label("Choice"));

        ch = new Choice();
        ch.add("Solaris");
        ch.add("Linux");
        ch.add("Aix");

        chPanel.add(ch);
        add(chPanel);

        lstPanel = new Panel(new FlowLayout(FlowLayout.LEFT));
        lstPanel.add(new Label("List"));

        lst = new List(3);
        lst.add("Solaris");
        lst.add("Linux");
        lst.add("Aix");
        lst.select(1);

        lstPanel.add(lst);
        add(lstPanel);

        cbPanel = new Panel(new FlowLayout(FlowLayout.LEFT));

        cb1 = new Checkbox("Solaris", true);
        cb2 = new Checkbox("Linux", true);
        cb3 = new Checkbox("Aix", false);

        cbPanel.add(cb1);
        cbPanel.add(cb2);
        cbPanel.add(cb3);

        add(cbPanel);

        rbPanel = new Panel(new FlowLayout(FlowLayout.LEFT));

        CheckboxGroup group = new CheckboxGroup();

        rb1 = new Checkbox("Solaris", group, false);
        rb2 = new Checkbox("Linux", group, true);
        rb3 = new Checkbox("Aix", group, false);

        rbPanel.add(rb1);
        rbPanel.add(rb2);
        rbPanel.add(rb3);

        add(rbPanel);

        btPanel = new Panel(new FlowLayout(FlowLayout.LEFT));

        btOk = new Button("Ok");
        btCancel = new Button("Cancel");

        btPanel.add(btOk);
        btPanel.add(btCancel);

        add(btPanel);

        btOk.addActionListener(e -> {
            System.out.println("Ok clicked");
        });

        btCancel.addActionListener(e -> {
            dispose();
        });

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new FrameExample();
    }
}

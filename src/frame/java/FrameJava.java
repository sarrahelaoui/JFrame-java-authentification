/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package frame.java;

/**
 *
 * @author MSI
 */
import java.awt.Button;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Frame;
import java.awt.Panel;

/**
 *
 * @author JIKOUKEN
 */
public class FrameJava {
public static void main(String[] args) {

    Frame f1 = new Frame("POO AV");
    f1.setSize(new Dimension(500, 500));

    Panel panel1 = new Panel();
    panel1.setSize(new Dimension(500, 500));
    panel1.setBackground(Color.DARK_GRAY);

    Button b1 = new Button("Confirm");
    panel1.add(b1);

    f1.add(panel1);
    f1.setVisible(true);
    f1.setclose
}
}
package net.juniezsaBacus;

import javax.swing.*;
import java.awt.*;
//import java.awt.event.ActionEvent;
//import java.awt.event.ActionListener;


public class GUImain extends JFrame{

    GUImain(){

        JFrame mainFrame = new JFrame("Student Information Management");

        mainFrame.setSize(1200,700);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setLocationRelativeTo(null);
        mainFrame.setResizable(false); 

        ImageIcon projIcon = new ImageIcon("stuinfo ICON.png");
        mainFrame.setIconImage(projIcon.getImage());
        mainFrame.getContentPane().setBackground(new Color(0xF2EEE5));

        mainFrame.setVisible(true);
    }

}

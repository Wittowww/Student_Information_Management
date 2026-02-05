package net.javaguides;

import javax.swing.*;


public class GUImain {
    
    public GUImain(){

    JFrame mainFrame = new JFrame();

        mainFrame.setSize(1200,750);
        mainFrame.setLayout(null);
        mainFrame.setLocationRelativeTo(null);
        mainFrame.setVisible(true);
        mainFrame.setResizable(false);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    JPanel firstPanel = new JPanel();
        firstPanel.setVisible(true);
        firstPanel.setSize (1150,200);
        firstPanel.setLocation(25,25);
        firstPanel.setBackground( new java.awt.Color(204, 229, 255) );

        mainFrame.add(firstPanel);
        
    }
}

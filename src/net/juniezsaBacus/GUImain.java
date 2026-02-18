package net.juniezsaBacus;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class GUImain extends JFrame {

    JButton startButton = new JButton();

    GUImain(){
        startFrame();
    }

    public void startFrame(){

        JFrame mainFrame = new JFrame("Student Information Management");

        mainFrame.setSize(1200,700);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setLocationRelativeTo(null);
        //startPanel.add(startButton);
        //mainFrame.add(startPanel);
        mainFrame.setVisible(true);

        ImageIcon projIcon = new ImageIcon("stuinfo ICON.png");
        mainFrame.setIconImage(projIcon.getImage());


    }

    
}

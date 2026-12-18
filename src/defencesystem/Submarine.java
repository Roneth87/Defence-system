/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package defencesystem;
import javax.swing.*;

/**
 *
 * @author USER
 */
public class Submarine extends SuperDefence {
     public Submarine(MainController controller) {

        super("Submarine", controller);

        JButton shoot = new JButton("Shoot");
        JButton sonar = new JButton("Sonar Operation");
        JButton tomahawk = new JButton("Tomahawk Missile");
        JButton trident = new JButton("Trident-2 Missile");

        shoot.setBounds(20, 50, 150, 30);
        sonar.setBounds(180, 50, 150, 30);
        tomahawk.setBounds(20, 90, 150, 30);
        trident.setBounds(180, 90, 150, 30);

        add(shoot);
        add(sonar);
        add(tomahawk);
        add(trident);

        controlButtons = new JButton[]{shoot, sonar, tomahawk, trident};

        setButtonsEnabled(false);
        setLocation(600,430);
        setVisible(true);
    }
    
    
}

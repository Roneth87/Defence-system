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
public class Helicopter extends SuperDefence {
     public Helicopter(MainController controller){

        super("Helicopter", controller);

        JButton shoot = new JButton("Shoot");
        JButton missile = new JButton("Missile Operation");
        JButton laser = new JButton("Laser Operation");

        shoot.setBounds(20, 50, 150, 30);
        missile.setBounds(180, 50, 150, 30);
        laser.setBounds(20, 90, 150, 30);

        add(shoot);
        add(missile);
        add(laser);

        controlButtons = new JButton[]{shoot, missile, laser};

        setButtonsEnabled(true); 
        setLocation(100,430);
        setVisible(true);
    }
    
    
}

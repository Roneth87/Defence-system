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
public class Tank extends SuperDefence{
     public Tank(MainController controller) {

        super("Tank", controller);

        JButton shoot = new JButton("Shoot");
        JButton missile = new JButton("Missile Operation");
        JButton redar = new JButton("Redar Operation");
        JButton rotate = new JButton("Rotate Shoot");

        shoot.setBounds(20, 50, 150, 30);
        missile.setBounds(180, 50, 150, 30);
        redar.setBounds(20, 90, 150, 30);
        rotate.setBounds(180, 90, 150, 30);

        add(shoot);
        add(missile);
        add(redar);
        add(rotate);

        controlButtons = new JButton[]{shoot, missile, redar, rotate};

        setButtonsEnabled(false);
        setLocation(1100,430);
        setVisible(true);
    }
    
}

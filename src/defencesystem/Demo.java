/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package defencesystem;

/**
 *
 * @author USER
 */
public class Demo {
     public static void main(String[] args){

        MainController mainController = new MainController();
        mainController.addDefenseObserver(new Helicopter(mainController));
        mainController.addDefenseObserver(new Tank(mainController));
        mainController.addDefenseObserver(new Submarine(mainController));
    }
    
}

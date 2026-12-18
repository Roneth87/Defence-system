/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package defencesystem;

/**
 *
 * @author USER
 */
public interface DefenseObserver {
    void updateArea(boolean isCleared);
    void updateStrength(Strength strength);
    void receiveMessage(String senderName, String message);

    
}

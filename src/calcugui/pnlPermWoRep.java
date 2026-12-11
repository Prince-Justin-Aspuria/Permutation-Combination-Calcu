/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calcugui;

import java.awt.*;
import javax.swing.*;


/**
 *
 * @author justi
 */
public class pnlPermWoRep extends JPanel{
    private Image bgimage;
    public pnlPermWoRep(){
        bgimage = new ImageIcon(
            getClass().getResource("/calcugui/images/PermWithoutRep.png")
        ).getImage();

        setOpaque(false);
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (bgimage!=null){
            g.drawImage(bgimage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}

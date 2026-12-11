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
public class pnlCombWoRep extends JPanel{
    private Image bgimage;
    public pnlCombWoRep(){
        bgimage = new ImageIcon(
            getClass().getResource("/calcugui/images/CombiWithoutRep.png")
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

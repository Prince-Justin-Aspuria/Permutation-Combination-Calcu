/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calcugui;

import javax.swing.*;
import java.awt.*;

/**
 *
 * @author justi
 */
public class pnlWelcome extends JPanel{
    private Image bgimage;
    public pnlWelcome(){
        bgimage = new ImageIcon(
            getClass().getResource("/calcugui/images/WelcomeSectionFinal.png")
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

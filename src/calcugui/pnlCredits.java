/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calcugui;

import java.awt.Graphics;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

/**
 *
 * @author justi
 */
public class pnlCredits extends JPanel{
    private Image bgimage;
    public pnlCredits(){
        bgimage = new ImageIcon(
            getClass().getResource("/calcugui/images/Credits.png")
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

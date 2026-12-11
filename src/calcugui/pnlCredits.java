/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calcugui;

import java.awt.Graphics;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
/**
 *
 * @author justi
 */
public class pnlCredits extends JPanel{
    private Image bgimage;
    private Image image;
    public pnlCredits(){
        bgimage = new ImageIcon(
            getClass().getResource("/calcugui/images/Credits.png")
        ).getImage();
        setImagePath("/calcugui/images/Credits.png");

        setOpaque(false);
    }
    
    public void setImagePath(String newPath) {
        try{
            // Reload the image into memory
            this.image = ImageIO.read(getClass().getResource(newPath));
            // Redraw the panel
            revalidate();
            repaint();
        } catch(IOException | IllegalArgumentException e){
             e.printStackTrace();
        }
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (bgimage!=null){
            g.drawImage(bgimage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}

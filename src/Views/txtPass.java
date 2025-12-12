
package Views;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JPasswordField;
import javax.swing.border.EmptyBorder;


public class txtPass extends JPasswordField {
    public txtPass() {
        super();
        setOpaque(false); 
        setBorder(new EmptyBorder(5, 15, 5, 15)); 
    }
    @Override
    protected void paintBorder(Graphics g) { }

    
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 30, 30);
        
        super.paintComponent(g);
        
        g2.setColor(new Color(200, 200, 200)); 
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 30, 30);
        
        g2.dispose();
    }
}

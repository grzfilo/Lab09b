package edu.shapes;

import java.awt.*;
import java.awt.font.FontRenderContext;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;

public class ElementTextRotated extends ElementText {

    int angle;

    public ElementTextRotated(String text, int x, int y, int a, Color color) {
        super(text, x, y, color);
        angle = a;
    }

    @Override
    public void draw(Graphics graphics, boolean selected) {
        Graphics2D g2 = (Graphics2D) graphics;
        graphics.setFont(font);
        graphics.setColor(color);
        AffineTransform orig = g2.getTransform();
        AffineTransform affineTransform = new AffineTransform();
        affineTransform.rotate(Math.toRadians(angle), 0,  0);
        Font rotatedFont = font.deriveFont(affineTransform);
        g2.setFont(rotatedFont);
        g2.drawString(text,X,Y);
        g2.setTransform(orig);
    }

    @Override
    public boolean select(int xk, int yk) {
        Rectangle2D r = font.getStringBounds(text,
            new FontRenderContext(null,
                RenderingHints.VALUE_TEXT_ANTIALIAS_DEFAULT,
                RenderingHints.VALUE_FRACTIONALMETRICS_DEFAULT));
        double a = r.getWidth();
        double b = r.getHeight();
        double ar = Math.toRadians(angle);
        int [] xx = new int[4];
        int [] yy = new int[4];
        xx[0] = X;
        yy[0] = Y;
        xx[1] = X + (int)Math.round(a*Math.cos(ar));
        yy[1] = Y + (int)Math.round(a*Math.sin(ar));
        xx[2] = xx[1] + (int)Math.round(b*Math.sin(ar));
        yy[2] = yy[1] - (int)Math.round(b*Math.cos(ar));
        xx[3] = X + (int)Math.round(b*Math.sin(ar));
        yy[3] = Y - (int)Math.round(b*Math.cos(ar));
        Polygon pp = new Polygon(xx, yy, 4);
        if(pp.contains(xk, yk)){
            DX = xk - X; DY = yk - Y;
            return true;
        }else{
            DX = 0; DY = 0;
            return false;
        }
    }
}

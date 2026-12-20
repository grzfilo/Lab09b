package edu.shapes;

import java.awt.*;
import java.awt.font.FontRenderContext;
import java.awt.geom.Rectangle2D;

public class ElementText implements IShape {
    String text;
    Font font;
    int X, Y;
    int DX, DY;
    Color color;

    public ElementText(String text, int x, int y, Color color) {
        this.text = text;
        X = x;  Y = y;
        this.color = color;
        font = new Font("Cambria", Font.BOLD, 48);
    }

    @Override
    public void draw(Graphics graphics, boolean selected) {
        graphics.setFont(font);
        graphics.setColor(color);
        Rectangle2D r = font.getStringBounds(text,
                new FontRenderContext(null,
                        RenderingHints.VALUE_TEXT_ANTIALIAS_DEFAULT,
                        RenderingHints.VALUE_FRACTIONALMETRICS_DEFAULT));
        graphics.drawString(text, X, (int)(Y+r.getHeight()));
    }

    @Override
    public void moveBy(int dx, int dy) {
        X += dx - DX; Y += dy - DY;
    }

    @Override
    public void moveTo(int x, int y) {
        X = x - DX; Y = y - DY;
    }

    @Override
    public boolean select(int xk, int yk) {
        Rectangle2D r = font.getStringBounds(text,
                new FontRenderContext(null,
                RenderingHints.VALUE_TEXT_ANTIALIAS_DEFAULT,
                RenderingHints.VALUE_FRACTIONALMETRICS_DEFAULT));
        if(xk>X && xk<X+r.getWidth() && yk>Y && yk<Y+r.getHeight()) {
            DX = xk - X; DY = yk - Y;
            return true;
        }else{
            return false;
        }
    }
}

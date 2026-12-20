package edu.shapes;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class RasterImage implements IShape {

    protected int X0, Y0;
    protected int OFX, OFY;
    protected int Width, Height;
    private Image img;

    public RasterImage(URL imgUrl, int X, int Y){
        ImageIcon im = new ImageIcon(imgUrl);
        this.img = im.getImage();
        X0 = X;  Y0 = Y;
        Width  = img.getWidth(null);
        Height = img.getHeight(null);
    };

    @Override
    public void draw(Graphics graphics, boolean selected) {
        if(null!=img)graphics.drawImage(img, X0, Y0, null);
    }

    @Override
    public void moveBy(int dx, int dy) {
        X0 += dx - OFX; Y0 += dy - OFY;
    }

    @Override
    public void moveTo(int x, int y) {
        X0 = x - OFX; Y0 = y - OFY;
    }

    @Override
    public boolean select(int xk, int yk) {
        if((xk>=X0)&&(xk<=X0+Width)&&(yk>Y0)&&(yk<Y0+Height)){
            OFX = xk - X0; OFY = yk - Y0;
            return true;
        }else{
            OFX = 0; OFY = 0;
            return false;
        }
    }
}

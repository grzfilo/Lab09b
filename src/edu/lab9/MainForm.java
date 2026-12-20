package edu.lab9;

import edu.shapes.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.URL;

import edu.libpanel.*;

public class MainForm extends JFrame {

    private JPanel mainPanel;
    private JPanel graphicArea;

    Document document;

    private JPopupMenu popup;

    private void createPopupMenu(){
        popup = new JPopupMenu("Zmiana kolejności");
        JMenuItem item;
        item = new JMenuItem("Przesuń na wierzch", null);
        item.addActionListener(e -> document.bringToFront());
        popup.add(item);
        item = new JMenuItem("Przesuń na spód", null);
        item.addActionListener(e -> document.sendToBack());
        popup.add(item);
    }

    private void graphicAreaMousePressed(MouseEvent evt) {
        if (evt.getButton() == MouseEvent.BUTTON1) {
            if (document.selectShape(evt.getX(), evt.getY()))
                document.redraw();
        }else if(evt.getButton() == MouseEvent.BUTTON3){
            if (document.selectShape(evt.getX(), evt.getY())) {
                popup.show(evt.getComponent(), evt.getX(), evt.getY());
                document.redraw();
            }
        }
    }

    private void graphicAreaMouseReleased() {
        document.deselectShape();
        document.redraw();
    }

    private void graphicAreaMouseDragged(MouseEvent evt) {
        document.moveSelectedTo(evt.getX(), evt.getY());
        long time = document.redraw();
        if (time > 0)
            setTitle(String.format("Kształtowniki, czas rysowania %d ms", time));
    }

    public MainForm(String title) throws HeadlessException {
        super(title);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setContentPane(mainPanel);
        this.pack();
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        createPopupMenu();

        graphicArea.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                super.mousePressed(e);
                graphicAreaMousePressed(e);
            }
            @Override
            public void mouseReleased(MouseEvent e) {
                super.mouseReleased(e);
                graphicAreaMouseReleased();
            }
        });
        graphicArea.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                super.mouseDragged(e);
                graphicAreaMouseDragged(e);
            }
        });
        document = new Document((PaintPanel) graphicArea);
        document.addShape(new ShapeCircle(200, 200, Color.lightGray,
                Color.RED, 70));
        document.addShape(new ShapeCircle(600, 300, Color.YELLOW,
                Color.BLUE, 90));

        document.addShape(new PolyRTriangle(400, 400, Color.yellow,
                Color.BLUE, 170, 125));
        document.addShape(new PolyRTriangle(700, 400, Color.gray,
                Color.BLACK, 90, 220));

        document.addShape(new ElementText("ABCDEF", 400, 300, new Color(20,200,20)));
        document.addShape(new ElementText("Grzegorz Filo", 800, 600, new Color(255,10,10)));

        document.addShape(new ElementTextRotated(
                "Plus 45 stopni", 100, 50, 45, new Color(255,10,255)));
        document.addShape(new ElementTextRotated(
                "Minus 60 stopni", 800, 600, -60, new Color(10,10,250)));

        document.addShape(new PolyRectPipe(700, 600, Color.CYAN, Color.DARK_GRAY, 250, 150, 40));

        document.addShape(new PolyAngleBar(400, 500, Color.CYAN, Color.DARK_GRAY, 80, 60));

        URL imageURL;
        imageURL = MainForm.class.getResource("/resource/img-01.png");
        document.addShape(new RasterImage(imageURL, 90, 600));
        imageURL = MainForm.class.getResource("/resource/img-02.png");
        document.addShape(new RasterImage(imageURL, 850, 100));
        imageURL = MainForm.class.getResource("/resource/img-03.png");
        document.addShape(new RasterImage(imageURL, 450, 600));


//        Random r = new Random();
//        for(int i=0; i<100; i++){
//            document.addShape(new CShapeCircle(100+r.nextInt(1000), 100+r.nextInt(600),
//                    new Color(r.nextInt(255),r.nextInt(255),r.nextInt(255)),
//                    new Color(r.nextInt(255),r.nextInt(255),r.nextInt(255)),
//                    r.nextInt(90)+10));
//        }


//        document.addShape(new CPolyRTriangle(500, 600, Color.yellow,
//                Color.BLUE, 200, 150));
//        document.addShape(new CPolyRectangle(800, 400, Color.gray,
//                Color.DARK_GRAY, 250, 100));
        document.redraw();
    }

    private void createUIComponents() {
        // TODO: place custom component creation code here
        graphicArea = new PaintPanel();
    }

}

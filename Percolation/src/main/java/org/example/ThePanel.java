package org.example;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class ThePanel extends JPanel {

    // other
    Random rand = new Random();
    Color backgroundColor = new Color(60, 60, 60);
    Color defColor = new Color(150, 150, 0);

    // settings
    final int SCREEN_WIDTH = 1200, SCREEN_HEIGHT = 800;
    int fieldWidth, fieldHeight;
    int lineLength;
    int centerOffset;
    int lineStroke;
    int pointSize;
    double p;

    // slider
    JSlider slider;
    int sliderHeight;

    // lists
    ArrayList<Double> consSchedule;
    Point[][] ovalsP;
    ArrayList<Point> linesP1;
    ArrayList<Point> linesP2;
    ArrayList<ArrayList<Color>> colorMatrix;

    void init() {
        sliderHeight = 60;
        fieldWidth = SCREEN_WIDTH; fieldHeight = SCREEN_HEIGHT - sliderHeight;

        lineLength = 20;
        centerOffset = lineLength / 3 - lineLength / 10;
        lineStroke = lineLength / 8;
        pointSize = lineLength / 2 - lineLength / 10;
        p = 0.50;

        consSchedule = new ArrayList<>();
        ovalsP = new Point[fieldHeight / lineLength][fieldWidth / lineLength];
        linesP1 = new ArrayList<>();
        linesP2 = new ArrayList<>();
        colorMatrix = getColorMatrix();

        create();
        initSlider();
    }

    void initSlider() {
        slider = new JSlider(0, 100, (int) (p * 100));
        slider.setPreferredSize(new Dimension(SCREEN_WIDTH, sliderHeight - 20));
        slider.setMinorTickSpacing(5);
        slider.setMajorTickSpacing(10);
        slider.setPaintLabels(true);
        slider.setPaintTicks(true);
        slider.addChangeListener(e -> {
            p = (double) slider.getValue() / 100;
            repaint();
        });
    }

    void create() {
        // points
        for (int i = 0; i < ovalsP.length; i++) {
            for (int j = 0; j < ovalsP[i].length; j++) {
                ovalsP[i][j] = new Point(lineLength * j + centerOffset, lineLength * i + sliderHeight + centerOffset);
            }
        }

        // lines
        for (int i = 0; i < ovalsP.length; i++) {
            for (int j = 0; j < ovalsP[i].length - 1; j++) {
                linesP1.add(ovalsP[i][j]);
                linesP2.add(ovalsP[i][j+1]);
            }
        }
        for (int i = 0; i < ovalsP.length - 1; i++) {
            for (int j = 0; j < ovalsP[i].length; j++) {
                linesP1.add(ovalsP[i][j]);
                linesP2.add(ovalsP[i+1][j]);
            }
        }

        // timerTasks
        for (int i = 0; i < linesP1.size(); i++) {
            consSchedule.add(rand.nextDouble(0.00, 1.00));
        }

        // color matrix
        for (int i = 0; i < ovalsP.length; i++) {
            for (int j = 0; j < ovalsP[i].length; j++) {
                colorMatrix.get(i).add(defColor);
            }
        }
    }

    Color colorLines(Point p) {
        

        return defColor;
    }

    ThePanel() {
        init();

        this.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
        this.setOpaque(true);
        this.setBackground(backgroundColor);

        this.add(slider);
    }

    public void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(backgroundColor);
        g2.fillRect(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);

        // DRAWING LINES
        for (int i = 0; i < linesP1.size(); i++) {
            if(consSchedule.get(i) > p) {
                g2.setStroke(new BasicStroke(lineStroke));
                g2.setColor(defColor);
                g2.drawLine(
                    linesP1.get(i).x + centerOffset,
                    linesP1.get(i).y + centerOffset,
                    linesP2.get(i).x + centerOffset,
                    linesP2.get(i).y + centerOffset
                );
            }
        }

        // DRAWING POINTS


        for (int i = 0; i < ovalsP.length; i++) {
            for (int j = 0; j < ovalsP[i].length; j++) {
                g2.setColor(defColor);
                g2.fillOval(ovalsP[i][j].x, ovalsP[i][j].y, pointSize, pointSize);
            }
        }
    }

    Point getPfromLineP(Point point) {
        for (int i = 0; i < ovalsP.length; i++) {
            for (int j = 0; j < ovalsP[0].length; j++) {
                if (ovalsP[i][j] == point) {
                    return new Point(j, i);
                }
            }
        }

        return new Point(0, 0);
    }

    ArrayList<ArrayList<Color>> getColorMatrix() {
        ArrayList<ArrayList<Color>> activeColors = new ArrayList<>();

        for (int i = 0; i < ovalsP.length; i++) {
            ArrayList<Color> sub = new ArrayList<>();

            for (int j = 0; j < ovalsP[0].length; j++) {
                sub.add(defColor);
            }

            activeColors.add(sub);
        }
        return activeColors;
    }
}

package org.example.gamecanvas;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Paddle extends GraphicsItem{

public Paddle(){
    this.width=0.2;
    this.height=0.05;
    this.x=0.5-(width/2);
    this.y=0.9;
}

    @Override
    public void draw(GraphicsContext gc) {
        gc.setFill(Color.GREEN);
        double realX = x*canvasWidth;
        double realY = y*canvasHeight;
        double realW=width*canvasWidth;
        double realH=height*canvasHeight;
        gc.fillRect(realX,realY,realW,realH);
    }
    public void moveTo(double mouseX){
    double normX=mouseX/canvasWidth;
    this.x=normX-(width/2);
    if(x<0) x=0;
    if(x+width>1)x=1-width;
    }
}

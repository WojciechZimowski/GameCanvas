package org.example.gamecanvas;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Ball extends GraphicsItem {
    private Point2D moveVector;
    private double vel;
    private double rad;
    public Ball(){
        this.width=0.03;
        this.height=this.width;
        this.rad=this.width/2.0;

        this.moveVector=new Point2D(1,-1).normalize();

        this.vel=0.4;
        this.x=0.5-rad;
        this.y=0.5-rad;
    }
    public void setPosition(Point2D p ){
        this.x=(p.getX()/canvasWidth)-rad;
        this.y=(p.getY()/canvasHeight)-rad;
    }
    public void updatePosition(double deltaTime) {
        if (moveVector == null) {
            moveVector = new Point2D(1, 1).normalize(); // fallback
        }
        this.x += moveVector.getX() * vel*deltaTime;
        this.y += moveVector.getY() * vel*deltaTime;

//        if (x <= 0 || x + width >= 1) {
//            moveVector = new Point2D(-moveVector.getX(), moveVector.getY());
//        }
//        if (y <= 0) {
//            moveVector = new Point2D(moveVector.getX(), -moveVector.getY());
//        }
    }
    public void bounceHorizontal(){
        moveVector=new Point2D(-moveVector.getX(), moveVector.getY());
    }
    public void bounceVertical(){
        moveVector=new Point2D(moveVector.getX(), -moveVector.getY());
    }
    public void bounceFromPaddle(double hitFactor){
        double maxAngle=Math.toRadians(60);
        double angle = hitFactor*maxAngle;
        double speed = vel;
        double dx = Math.sin(angle);
        double dy = -Math.cos(angle);
        moveVector=new javafx.geometry.Point2D(dx, dy).normalize().multiply(speed/vel);
    }

    @Override
    public void draw(GraphicsContext gc) {
        gc.setFill(Color.AQUA);
        double realX = x*canvasWidth;
        double realY = y*canvasHeight;
        double realW = width*canvasWidth;
        double realH = height*canvasHeight;
        gc.fillOval(realX,realY,realW,realH);

    }
    public double getTop(){
        return y;
    }
    public double getBottom(){
        return y+height;
    }
    public double getLeft(){
        return x;
    }
    public double getRight(){
        return x+width;
    }
}

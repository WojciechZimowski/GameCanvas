package org.example.gamecanvas;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Brick extends GraphicsItem{
    private static int gridRows;
    private static int gridCols;
    private Color color;
    private int gridX;
    private int gridY;
    //musi byc static aby tak zrobic
    public static void setGridSize(int rows, int cols) {
        gridRows = rows;
        gridCols = cols;
    }

    public Brick(int gridX, int gridY, Color color) {
        this.gridY = gridY;
        this.gridX = gridX;
        this.color = color;

        this.x=(double) gridX/gridCols;
        this.y=(double) gridY/gridRows;
        this.width=1.0/gridCols;
        this.height=1.0/gridRows;

    }


    @Override
    public void draw(GraphicsContext gc) {
        double realX = x*canvasWidth;
        double realY = y*canvasHeight;
        double realW = width*canvasWidth;
        double realH = height*canvasHeight;
        gc.setFill(color);
        gc.fillRect(realX, realY, realW, realH);
        gc.setFill(color.brighter());
        gc.fillRect(realX, realY, realW, realH*0.2);
        gc.setFill(color.darker());
        gc.fillRect(realX+realW*0.8, realY, realW*0.2, realH);

    }
    public enum CrushType{
        NoCrush,
        HorizontalCrush,
        VerticalCrush

    }
    public CrushType checkCollision(Ball ball) {
        double brickLeft = x;
        double brickRight = x + width;
        double brickTop = y;
        double brickBottom = y + height;

        double ballLeft = ball.getLeft();
        double ballRight = ball.getRight();
        double ballTop = ball.getTop();
        double ballBottom = ball.getBottom();

        // sprawdzamy czy w ogóle się nachodzą
        boolean collisionX = ballRight >= brickLeft && ballLeft <= brickRight;
        boolean collisionY = ballBottom >= brickTop && ballTop <= brickBottom;
        if (!collisionX || !collisionY) {
            return CrushType.NoCrush;
        }

        // policz faktyczne overlapy
        double overlapLeft   = Math.abs(ballRight - brickLeft);
        double overlapRight  = Math.abs(brickRight - ballLeft);
        double overlapTop    = Math.abs(ballBottom - brickTop);
        double overlapBottom = Math.abs(brickBottom - ballTop);

        double minOverlapX = Math.min(overlapLeft, overlapRight);
        double minOverlapY = Math.min(overlapTop, overlapBottom);

        if (minOverlapX < minOverlapY) {
            return CrushType.HorizontalCrush;
        } else {
            return CrushType.VerticalCrush;
        }
    }

}

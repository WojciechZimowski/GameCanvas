package org.example.gamecanvas;

import javafx.animation.AnimationTimer;
import javafx.geometry.Point2D;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import javafx.scene.input.MouseEvent;

import java.util.ArrayList;
import java.util.List;

public class GameCanvas extends Canvas {
    private final GraphicsContext gc;
    private final Paddle paddle;
    private final Ball ball;
    private List<Brick> bricks=new ArrayList<Brick>();

    private boolean gameStarted=false;

    public GameCanvas(double width, double height) {
        super(width, height);
        this.gc = getGraphicsContext2D();

        // ustawiamy rozmiar kanwy w klasie bazowej
        GraphicsItem.setCanvasSize(width, height);

        this.paddle = new Paddle();
        this.ball = new Ball();

        // przechwytywanie ruchu myszy
        this.setOnMouseMoved(this::handleMouseMove);
        this.setOnMouseClicked(e -> startGame());

        AnimationTimer timer = new AnimationTimer() {
            private long lastUpdate=0;
            @Override
            public void handle(long now) {
                if(lastUpdate==0) {
                    lastUpdate=now;
                    return;
                }
                double deltaTime=(now-lastUpdate)/1_000_000_000.0;
                lastUpdate=now;

                draw(deltaTime);
            }
        };
        timer.start();
    }
    private void handleMouseMove(MouseEvent e) {
        paddle.moveTo(e.getX());
        if(!gameStarted){
            Point2D pos =new Point2D(
                    paddle.getX()*getWidth()+paddle.getWidth()*getWidth()/2,
                    paddle.getY()*getHeight()-10
            );
            ball.setPosition(pos);
        }

    }
    public void loadLevel(){
        Brick.setGridSize(20, 10);
        bricks.clear();

        Color[] colors = {
                Color.RED, Color.OLIVE,Color.ORANGE,Color.GRAY
        };
        for(int row =2; row<=7; row++){
            Color color = colors[(row-2)%colors.length];
            for(int col =0; col<10; col++){
                bricks.add(new Brick(col, row, color));
            }
        }
    }
    private void startGame(){
        gameStarted=true;
    }

    public void draw(double deltaTime) {
        // tło
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, getWidth(), getHeight());

        // rysujemy paddle
        paddle.draw(gc);
        if(gameStarted){
            ball.updatePosition(deltaTime);
            if(shouldBallBounceHorizontally()){
                ball.bounceHorizontal();
            }
            if(shouldBallBounceVertically()||shouldBallBounceFromPaddle()){
                ball.bounceVertical();
            }
        }
        ball.draw(gc);
        for(Brick brick:bricks){
            brick.draw(gc);
        }
        for(int i = bricks.size()-1; i>=0; i--){
            Brick brick=bricks.get(i);
            Brick.CrushType crushType = brick.checkCollision(ball);
            if(crushType!=Brick.CrushType.NoCrush){
                switch (crushType){
                    case HorizontalCrush->ball.bounceHorizontal();
                    case VerticalCrush->ball.bounceVertical();
                }
                bricks.remove(i);

            }

        }
        if (shouldBallBounceFromPaddle()) {
            double paddleCenter = paddle.getX() + paddle.getWidth() / 2;
            double ballCenter = ball.getX() + ball.getWidth() / 2;
            double hitFactor = (ballCenter - paddleCenter) / (paddle.getWidth() / 2);

            // ograniczamy do [-1, 1]
            hitFactor = Math.max(-1, Math.min(1, hitFactor));

            ball.bounceFromPaddle(hitFactor);
        }
    }
    private boolean shouldBallBounceHorizontally(){
        return ball.getX()<=0 || ball.getX()+ball.getWidth()>=1;
    }
    private boolean shouldBallBounceVertically(){
        return ball.getY()<=0;

    }
    private boolean shouldBallBounceFromPaddle(){
        double ballBottom = ball.getY()+ball.getHeight();
        double paddleTop = paddle.getY();
        boolean verticallyAligned = ballBottom>=paddleTop && ball.getY() < paddleTop+paddle.getHeight();
        boolean horizontallyAligned = ball.getX()+ball.getWidth()>=paddle.getX() &&
                ball.getX()<=paddle.getX()+paddle.getWidth();

        return verticallyAligned && horizontallyAligned;

    }


}

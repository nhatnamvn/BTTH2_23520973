import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class Background extends JPanel implements ActionListener, KeyListener {
    int boardWidth = 360;
    int boardHeight = 640;
    Image backgroundImg, birdImg, topPipeImg, bottomPipeImg;
    Bird flappyBird;
    ArrayList<Pipe> pipes;
    Timer gameTimer;
    Timer placePipeTimer;
    boolean gameOver = false;
    float score = 0;

    public Background() {
        setPreferredSize(new Dimension(boardWidth, boardHeight));
        setFocusable(true); 
        addKeyListener(this);
        setFocusTraversalKeysEnabled(false);
        backgroundImg = new ImageIcon("flappybirdbg.png").getImage();
        birdImg = new ImageIcon("flappybird.png").getImage();
        topPipeImg = new ImageIcon("toppipe.png").getImage();
        bottomPipeImg = new ImageIcon("bottompipe.png").getImage();
        flappyBird = new Bird(birdImg);
        pipes = new ArrayList<Pipe>();
        placePipeTimer = new Timer(1500, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                placePipes();
            }
        });
        placePipeTimer.start();
        gameTimer = new Timer(1000 / 60, this);
        gameTimer.start();
    }

    public void placePipes() {
        int topPipeY = (int) (0.25 * boardHeight * (1 + Math.random()) - 512); 
        int distance = 150;
        Pipe topPipe = new Pipe(topPipeImg, boardWidth, topPipeY);
        pipes.add(topPipe);
        Pipe bottomPipe = new Pipe(bottomPipeImg, boardWidth, topPipeY + 512 + distance);
        pipes.add(bottomPipe);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g) {
        g.drawImage(backgroundImg, 0, 0, boardWidth, boardHeight, null);
        g.drawImage(flappyBird.img, flappyBird.x, flappyBird.y, flappyBird.width, flappyBird.height, null);        
        for (Pipe pipe : pipes) {
            g.drawImage(pipe.img, pipe.x, pipe.y, pipe.width, pipe.height, null);
        }
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 25));
        if (gameOver) {
            g.drawString("Game Over: " + String.valueOf((int)score), 10, 320); 
            g.drawString("Press Space/Tab to Restart", 10, 360);
        } else {
            g.drawString(String.valueOf((int)score), 175, 50);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            flappyBird.move();
            for (int i = 0; i < pipes.size(); i++) {
                Pipe pipe = pipes.get(i);
                pipe.move();
                if (!pipe.isPassed && flappyBird.x > pipe.x + pipe.width) {
                    pipe.isPassed = true;
                    score += 0.5; 
                }
                if (checkCollision(pipe)) {
                    gameOver = true;
                }
            }
            if (flappyBird.y >= boardHeight - flappyBird.height) {
                gameOver = true;
            }
            if (gameOver) {
                gameTimer.stop();
                placePipeTimer.stop();
            }
        }
        repaint(); 
    }

    boolean checkCollision(Pipe pipe) {
        int offset = 4; 
        int birdLeft = flappyBird.x + offset;
        int birdRight = flappyBird.x + flappyBird.width - offset;
        int birdTop = flappyBird.y + offset;
        int birdBottom = flappyBird.y + flappyBird.height - offset;
        int pipeLeft = pipe.x;
        int pipeRight = pipe.x + pipe.width;
        int pipeTop = pipe.y;
        int pipeBottom = pipe.y + pipe.height;
        return birdLeft < pipeRight &&
               birdRight > pipeLeft &&
               birdTop < pipeBottom &&
               birdBottom > pipeTop;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE || e.getKeyCode() == KeyEvent.VK_ENTER) {
            if (gameOver) {
                restartGame(); 
            } else {
                flappyBird.jump(); 
            }
        }
        if (e.getKeyCode() == KeyEvent.VK_TAB && gameOver) {
            restartGame();
        }
    }

    public void restartGame() {
        flappyBird.reset();
        pipes.clear(); 
        score = 0;
        gameOver = false;
        gameTimer.start();
        placePipeTimer.start();
    }

    @Override
    public void keyTyped(KeyEvent e) {}
    @Override
    public void keyReleased(KeyEvent e) {}
}
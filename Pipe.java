import java.awt.Image;

public class Pipe {
    int x, y, width, height;
    Image img;
    boolean isPassed = false; 

    public Pipe(Image img, int x, int y) {
        this.img = img;
        this.x = x;
        this.y = y;
        this.width = 64;
        this.height = 512;
    }

    public void move() {
        this.x -= 5;
    }
}
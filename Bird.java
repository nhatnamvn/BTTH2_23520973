import java.awt.Image;

public class Bird {
    int x, y, width, height;
    Image img;
    int velocity = 0; 
    int gradient = 1;
    public Bird(Image img) {
        this.img = img;
        this.x = 20;
        this.y = 100;
        this.width = 36;
        this.height = 20;
    }

    public void move() {
        this.velocity += this.gradient; 
        this.y += this.velocity;       
        if (this.y < 0) {
            this.y = 0;
            this.velocity = 0;
        }
    }

    public void jump() {
        this.velocity = -10; 
    }

    public void reset() {
        this.x = 20;
        this.y = 100;
        this.velocity = 0;
    }
}
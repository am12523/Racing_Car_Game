import processing.core.PApplet;
import processing.core.PImage;

/** One car: a position, a picture, and an overlap test. */
public class Car {
    private static final int EDGE = 12;     // the pictures have a soft shadow around the car

    private final PImage picture;
    private float x, y;

    public Car(PApplet app, String file, float x, float y) {
        this.picture = app.loadImage(file);
        moveTo(x, y);
    }

    public void moveTo(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public void moveBy(float dx, float dy) {
        moveTo(x + dx, y + dy);
    }

    public void draw(PApplet app) {
        app.image(picture, x, y);
    }

    public boolean touches(Car o) {
        return x + EDGE < o.x + o.picture.width - EDGE && x + picture.width - EDGE > o.x + EDGE
                && y + EDGE < o.y + o.picture.height - EDGE && y + picture.height - EDGE > o.y + EDGE;
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public int getWidth() {
        return picture.width;
    }

    public int getHeight() {
        return picture.height;
    }
}

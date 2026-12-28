import processing.core.PApplet;

/** Desktop version. Arrow keys to steer, R to start again. */
public class RacingGame extends PApplet {
    private static final int STEER = 6;

    private Car player, other;
    private float speed, stripes;
    private int passed;
    private boolean over;

    @Override
    public void settings() {
        size(800, 600);
    }

    @Override
    public void setup() {
        // Pictures can only be loaded once the sketch is running, so not in a field initialiser
        player = new Car(this, "gamecar1.png", 0, 0);
        other = new Car(this, "gamecar2.png", 0, 0);
        restart();
    }

    private void restart() {
        player.moveTo((width - player.getWidth()) / 2f, height - player.getHeight() - 10);
        speed = 5;
        passed = 0;
        over = false;
        sendOther();
    }

    private void sendOther() {
        other.moveTo(random(width - other.getWidth()), -other.getHeight());
    }

    @Override
    public void draw() {
        if (!over) update();
        background(70);
        fill(255);
        noStroke();
        for (float y = stripes - 80; y < height; y += 80) rect(width / 2f - 3, y, 6, 40);
        other.draw(this);
        player.draw(this);
        textAlign(LEFT);
        textSize(20);
        text("Passed: " + passed, 16, 30);
        if (over) {
            textAlign(CENTER);
            textSize(46);
            text("GAME OVER", width / 2f, height / 2f);
            textSize(20);
            text("Press R to drive again", width / 2f, height / 2f + 34);
        }
    }

    private void update() {
        stripes = (stripes + speed) % 80;
        other.moveBy(0, speed);
        if (keyPressed && keyCode == LEFT) player.moveBy(-STEER, 0);
        if (keyPressed && keyCode == RIGHT) player.moveBy(STEER, 0);
        player.moveTo(constrain(player.getX(), 0, width - player.getWidth()), player.getY());
        if (other.getY() > height) {
            passed++;
            speed += .3f;
            sendOther();
        }
        over = player.touches(other);
    }

    @Override
    public void keyPressed() {
        if (over && (key == 'r' || key == 'R')) restart();
    }

    public static void main(String[] args) {
        PApplet.main("RacingGame");
    }
}

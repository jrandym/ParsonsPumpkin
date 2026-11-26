import processing.core.PApplet;

// This is the main class that runs the Processing sketch
public class Sketch extends PApplet {
    // Processing sketch code goes here

    public void settings() {
        // fullScreen();
        size(800, 400);
    }

    public void setup() {

    }

    public void draw() {
        // unscramble these lines
        background(250, 235, 210);
        noStroke(); // no outline for shapes
        fill(120, 80, 50); // brown
        rect(0, 320, 400, 80); // ground
        fill(255, 215, 0); // yellow for pumpkins
        strokeWeight(3); // set outline thickness 
        stroke(170, 80, 10); // brown outline
        ellipse(140, 250, 120, 150); // left pumpkin
        ellipse(260, 250, 120, 150); // right pumpkin
        ellipse(200, 250, 130, 160); // middle pumpkin
        noStroke(); // no outline for shapes
        fill(139, 69, 19); // dark brown for stem
        rect(192, 145, 16, 35); // stem
        fill(0, 100, 0); // dark green for leaf
        ellipse(225, 160, 40, 20); // leaf
    }
}

import kareltherobot.*;

public class Main implements Directions {
    public static void main(String[] args) {
        World.readWorld("worlds/default.wld"); // optional: load a world file
        World.setSize(12, 12);                  // ensure world big enough
        World.setVisible(true);

        Robot r = new Robot(2, 8, East, 100); // start position, direction, beepers

 
        r.turnLeft();
        r.turnLeft();
        r.move();
        r.putBeeper();
        r.turnLeft();
        r.turnLeft();
        r.turnLeft();
        r.move();
        r.putBeeper();
        r.turnLeft();
        r.turnLeft();
        r.move();
        r.turnLeft();
        r.move();
        r.putBeeper();
        r.move();
        r.putBeeper();
        r.turnLeft();
        r.move();
        r.putBeeper();
        r.move();
        r.putBeeper();
        r.move();
        r.putBeeper();
        r.move();
        r.putBeeper();
        r.turnLeft();
        r.putBeeper();
        r.turnLeft();
        r.turnLeft();
        r.turnLeft();
        r.move();
        r.putBeeper();
        r.move();
        r.putBeeper();
        r.turnLeft();
        r.move();
        r.putBeeper();
        r.turnLeft();
        r.turnLeft();
        r.move();
        r.move();
        r.putBeeper();
        r.turnLeft();
        r.turnLeft();
        r.move();
        r.move();
        r.move();
        r.move();
        r.move();
        r.putBeeper();
        r.turnLeft();
        r.move();
        r.move();
        r.move();
        r.turnLeft();
        r.turnLeft();
        r.turnLeft();
        r.move();
        r.putBeeper();
        r.turnLeft();
        r.move();
        r.move();
        r.move();
        r.turnLeft();
        r.turnLeft();
        r.turnLeft();
        r.move();
        r.putBeeper();
        r.turnLeft();
        r.turnLeft();
        r.turnLeft();
        r.move();
        r.move();
        r.move();
        r.turnLeft();
        r.move();
        r.putBeeper();
        r.turnLeft();
        r.turnLeft();
        r.turnLeft();
        r.move();
        r.move();
        r.move();
        r.turnLeft();
        r.move();
        r.putBeeper();
        r.turnLeft();
        r.turnLeft();
        r.turnLeft();
        r.move();
        
        
    }
}

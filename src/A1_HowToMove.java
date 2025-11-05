public class A1_HowToMove extends World {

    int redColor;
    int width;

    public void go() {

        System.out.println("This message will be printed to the window below.");
        plane.pausetime = 1;
        width = plane.random(1, 70);
        plane.trailWidth = width;
        plane.startingAngle(0);
        plane.isTrail = true;


        redColor = plane.random(0, 255);
        plane.setColor(redColor, 90, 90);
        house();
        tri(20);
        sqr(200);
    }

    public void sqr(int size) {
        plane.move(size);
        plane.isTrail = true;
        plane.move(size);
        plane.isTrail = true;
        plane.move(75);
        plane.isTrail = true;
        plane.turn(-90);
        plane.isTrail = true;
        plane.move(size);
        plane.turn(-90);
        plane.isTrail = true;
        plane.move(375);
        plane.turn(-90);
        plane.isTrail = true;
        plane.move(size);
    }

    public void tri(int size) {
        plane.pausetime = 1;
        plane.startingAngle(0);
        plane.isTrail = true;

        plane.move(size);
        plane.turn(120);
        plane.move(size);
        plane.turn(120);
        plane.move(size);
        plane.turn(120);

    }

    public void house() {


        plane.pausetime = 1;
        plane.startingAngle(0);
        plane.isTrail = true;


        plane.isTrail = true;
        plane.move(150);
        plane.isTrail = true;
        plane.move(75);
        plane.isTrail = true;
        plane.turn(-90);
        plane.isTrail = true;
        plane.move(150);
        plane.turn(-90);
        plane.isTrail = true;
        plane.move(375);
        plane.turn(-90);
        plane.isTrail = true;
        plane.move(150);
        plane.pausetime = 1;
        plane.startingAngle(0);
        plane.isTrail = true;
        plane.move(370);
        plane.turn(120);
        plane.move(375);
        plane.turn(120);
        plane.move(375);
        plane.turn(120);

    }





}






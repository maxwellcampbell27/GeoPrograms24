public class B0_BasicLoop extends World {

    public void go() {
        plane.isTrail = true;
        plane.trailWidth = 2;
        plane.pausetime = 0;

//todo: make gradient go up and down
        for (int x = 0; x < 1000; x = x + 1) {   //x controls how many rows
            plane.isTrail = false;
            plane.teleport(0, 1 +  1*x + 1);
            for (int y = 1; y < 100; y = y + 1) { // y controls how many cols
                System.out.println("y: " + y);
                plane.square(1);
                plane.setColor(y, 120 + x/3, 150);
                plane.isTrail = false;
                plane.startingAngle(0);
                plane.move(1);
                plane.turn(-90);
                plane.isTrail = true;


            }
        }
    }
}

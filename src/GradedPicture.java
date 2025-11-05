public class GradedPicture extends World {
    //Variables of color
    public int red;
    public int blue;
    public int green;

    public void go() {
        tri(20);
        house();
        //Todo: Make an image using following below
        //Variables
        //Methods
        //Methods with parameters
        //For loops
        //Conditional statements (aka if statements)
        //Nested loops
        //comments that describe what is going on
        plane.loadBackGround("Killmonger.png");
        // plane.showBackGround();

//for loop that creates color in image
        for (int y = 1; y < 600; y = y + 1) {
            //nested for loop
            for (int x = 200; x < 950; x = x + 1) {
                plane.teleport(x, y);

                red = plane.howMuchRed();
                blue = plane.howMuchBlue();
                green = plane.howMuchGreen();
                plane.teleport(-x + 1050, 70 + y);

                if (red < 200 && red > 22 && green > 15 && blue < 200 && plane.xpos > 315 && plane.ypos > 500) {
                    plane.setPixelColor(1, 50, 150);
                } else {
                    plane.setPixelColor(red, green, blue);
                }
                if (red < 200 && red > 22 && green > 15 && blue < 200 && plane.xpos > 520 && plane.ypos > 330) {
                    plane.setPixelColor(1, 50, 150);
                }
//                    if (red < 200 && green > 15 && blue < 200 && plane.xpos > 300 && plane.ypos > 515) {
//                        plane.setPixelColor(1, 50, 150);
//                    } else {
//                        plane.setPixelColor(red, green, blue);
//                        if (red < 200 && green > 15 && blue < 200 && plane.xpos > 300 && plane.ypos > 500) {
//                            plane.setPixelColor(1, 50, 150);
//                        }
//                        if (red < 200 && green > 15 && blue < 200 && plane.xpos > 334 && plane.ypos > 510) {
//                            plane.setPixelColor(1, 50, 150);
//                        } else {
//                            plane.setPixelColor(red, green, blue);
////                            if (red < 200 && green > 15 && blue < 200 && plane.xpos > 530 && plane.ypos > 350) {
////                                plane.setPixelColor(1, 50, 150);
////                            }
//                        }
//                if (plane.xpos < 25 && plane.ypos < 490) {
//                    plane.setPixelColor(blue, red, green);
//
//                    if (red >= 180 && green > 200 && blue >= 150) {
//                        plane.setPixelColor(red, 75 + x / 4, 20);
//                    } else {
//                        plane.setPixelColor(red, green, blue);
////conditional statements establishing conditions for the color in my image
//                    }
//                }

//                    }

            }
        }
//        plane.showBackGround();

    }

    //}
    public void tri(int size) {
        plane.teleport(30, 56);
        plane.pausetime = 1;
        plane.startingAngle(0);
        plane.isTrail = true;

        plane.move(size);
        plane.turn(120);
        plane.move(size);
        plane.turn(120);
        plane.move(size);
        plane.turn(120);
        plane.teleport(19, 375);
        for (int y = 1; y < 600; y = y + 1) {
            plane.pausetime = 0;
            plane.move(size);
            plane.turn(120);
            plane.move(size);
            plane.turn(120);
            plane.move(size);
            plane.turn(120);
            plane.teleport(70, 680);
        }
        plane.move(800);
        plane.turn(90);
        plane.move(620);
        plane.turn(90);
        plane.move(785);
        plane.turn(90);
        plane.move(620);


    }
    public void house() {
        plane.teleport(923, 408);
        int random = plane.random(0, 2);
        plane.isTrail = true;
        plane.pausetime = 0;

            plane.house(50);
        plane.teleport(923, 79);
        plane.isTrail = true;
        plane.pausetime = 0;

        plane.house(50);

        plane.teleport(923, 712);
        plane.isTrail = true;
        plane.pausetime = 0;

        plane.house(50);


    }
}







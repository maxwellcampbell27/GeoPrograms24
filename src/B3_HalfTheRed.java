public class B3_HalfTheRed extends World {
    public int red;
    public int blue;
    public int green;

    public void go() {
        plane.loadBackGround("AdventureTime.png");
  //     plane.showBackGround();


        for (int y = 1; y < 350; y = y + 1) {
            for (int x = 1; x < 425; x = x + 1) {
                plane.teleport(x, y);

                red = plane.howMuchRed();
                green = plane.howMuchGreen();
                blue = plane.howMuchBlue();
                plane.teleport(-x + 740, 600 - y);

               if(red >= 190 && green > 149 && blue >= 235){
                    plane.setPixelColor(0,0,20);
              }
             if(plane.xpos <350 && plane.ypos <350) {
                    plane.setPixelColor(blue, blue, blue);
              }
                else{
                    plane.setPixelColor(red,green,blue);
                   if(red < 150 && green > 149 && blue >= 235){
                       plane.setPixelColor(red, 135 + x/3, 100);
                   }
                   else{
                       plane.setPixelColor(red,green,blue);
                   }
//                }
            }
        }
//        plane.teleport(100, 100);
//        int random = plane.random(0, 2);
//        plane.isTrail = true;
//        plane.pausetime = 0;
//
//        if(random== 0) {
//            plane.circle(100);
//        }
//        else {
//            plane.house(100);
    }
}


}

//todo: filter only the purple princess
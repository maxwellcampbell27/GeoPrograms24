public class ExitTicket extends World{
    int distance;
    public void go() {
        for(int y = 0; y < 4; y = y+1){
            plane.pausetime = 0;
    distance = plane.random(1,1000);
    plane.isTrail = true;
    plane.move(distance);

   plane.turn(90);
}
}
}
//TODO: make a variable distance. give it a random value between 1, and 1000
//draw a like the length of distande
//TODO: Make a method called go don't forget {}()
//TODO: add a  form loop that runs 4 times (optional numbers 0-4 or 1-5)
//put the distance stuff in the for loop
//add a plane.turn(90); after the distance move

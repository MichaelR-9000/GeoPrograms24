public class ExitTicket extends World {

    public void go() {

        int distance;
        plane.pausetime = 1;



        for (int x = 1; x < 5; x = x + 1) {

            distance = plane.random(10, 300);
            plane.trailWidth = 12;
            plane.isTrail = true;
            plane.move(distance);
            plane.turn(90);


        }
    }


}

public class B0_BasicLoop extends World {

    public void go() {

        plane.pausetime = 0;
        plane.isTrail = false;
        plane.trailWidth = 2;
        plane.move(200);

        plane.teleport(200, 500);

        for (int i = 1; i < 7; i = i+1) {
            System.out.println(i*i);


            }





        /*for (int x = 0; x < 100; x = x + 1) {
            plane.startingAngle(0);
            plane.isTrail = false;
            //plane.trailWidth = x+2;
            plane.setColor(50, 200, 50 + x * 2);
            plane.teleport(200, 50 + x + 1);
            for (int y = 0; y < 300; y = y + 1) {
                System.out.println("y: " + y);
                plane.move(1);
                //plane.turn(2);
                plane.isTrail = true;
                plane.square(2);
                plane.isTrail = false;


            }


        }
        /*for (int x = 0; x < 100; x = x + 1) {
            plane.startingAngle(0);
            plane.isTrail = false;
            //plane.trailWidth = x+2;
            plane.setColor(50, 50 + x * 5, 200);
            plane.teleport(600, 145 + 50 * x / 2 + 1);
            for (int y = 0; y < 200; y = y + 1) {
                System.out.println("y: " + y);
                plane.move(6);
                plane.isTrail = true;
                plane.square(1);
                plane.turn(2);
                plane.isTrail = false;


            }*/


        }
    }





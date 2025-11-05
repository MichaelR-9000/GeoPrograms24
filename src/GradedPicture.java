public class GradedPicture extends World {
    public int red;
    public int blue;
    public int green;
    int random;
    int randomtwo;

    public void go() {
        plane.pausetime = 0;
        plane.teleport(0, 0);
        sky();
        stars(10);
        sand();
        plane.teleport(100, 300);
        tree();
        plane.teleport(700, 400);
        tree();
        plane.setColor(255, 255, 0);
        plane.teleport(475, 100);
        circle(50);
        for (int y = 0; y < 5; y = y + 1) {             //Loop which randomly decides positions for the clouds in the sky
            random = plane.random(0, 800);
            randomtwo = plane.random(20, 240);
            plane.teleport(random, randomtwo);
            clouds(plane.random(20,40));

        }





        //SKY (need to make into a method)

    }

    public void clouds(int size) {  //Method for clouds. each has a random position within a given space as shown above in the (Lines 21-25)
        for (int y = 0; y < 3; y = y + 1) {
            plane.isTrail = false;
            random = plane.random(50,90);
            plane.setColor(150+random,150+random,150+random); //makes each segment of cloud a different shade of gray
            plane.move(size+10);
            plane.isTrail = true;
            circle(size);
            plane.isTrail = false;
            plane.startingAngle(0);






        }
    }

    public void stars(int size) { //method for stars. Like the clouds each has a random position within a given space(0-1000,0-250)
        for (int y = 0; y < 50; y = y + 1) {
            plane.isTrail = true;
            random = plane.random(0,1000);
            randomtwo = plane.random(0,250);
            plane.teleport(random,randomtwo);
            plane.setColor(150, 0, 250);
            circle(size*3);                 //outer layer of star
            plane.setColor(200,50,250);
            circle(size*2);                 //second layer
            plane.setColor(250,100,250);
            circle(size);                        //center of star



        }
    }

        public void circle ( int size){ //method that creates a circle. used for cloud,star,tree, and the sun
            for (int x = 0; x < 90; x = x + 1) {
                plane.move(size);
                plane.turn(178);
                plane.move(size);


            }
        }

        public void sky () { //method for sky
            for (int y = 0; y < 800; y = y + 1) {
                for (int x = 0; x < 1000; x = x + 1) {
                    plane.teleport(x, y);
                    plane.setPixelColor(150 - y / 6, 0, 250 - y / 6);



                }
            }
        }

        public void sand () { //method for sand/beach

            plane.setColor(210, 180, 140);
            plane.isTrail = true;
            plane.teleport(0, 610);
            plane.trailWidth = 200;
            plane.startingAngle(-25);
            for (int x = 0; x < 1000; x = x + 40) { //makes the sand look like a dune or island by curving
                plane.turn(-2);
                plane.move(35);
            }
            plane.startingAngle(90);
            plane.move(99);
            plane.turn(-90);
            plane.move(670);

        }

        public void tree () { //method for tree and leaves


            plane.setColor(70, 30, 30);
            plane.trailWidth = 10;
            for (int y = 0; y < 10; y = y + 1) {
                random = plane.random(0, 2);

                if (random == 0) {
                    plane.startingAngle(y * 2 + 90);
                } else {
                    plane.startingAngle(y / 2 + 90);
                }
                plane.setColor(70+y*2, 30, 30);
                plane.move(30);
                plane.turn(10);

                circle(40);

            }
            plane.setColor(10, 200, 30);
            plane.startingAngle(-90);
            plane.isTrail = false;
            plane.move(300);
            for (int x = 0; x < 40; x = x + 10) {
                plane.setColor(10, 200 + x, 30);
                plane.isTrail = true;
                circle(40);
                plane.isTrail = false;
                plane.startingAngle(0);
                plane.turn(-x);
                plane.move(50);


            }
            plane.startingAngle(-90);
            plane.move(50);
            plane.startingAngle(180);
            plane.move(200);

            for (int x = 0; x < 40; x = x + 10) {
                plane.setColor(10, 200 + x, 30);
                plane.isTrail = true;
                circle(40);
                plane.isTrail = false;
                plane.startingAngle(180);
                plane.turn(x);
                plane.move(50);

            }
            plane.isTrail = true;


        }
    }









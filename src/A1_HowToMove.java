public class A1_HowToMove extends World {


    int width;
    int redColor;
    int greenColor;
    int blueColor;

    public void go() {
        System.out.println("This message will be printed to the window below.");

        width = plane.random(5, 20);
        plane.trailWidth = width;
        redColor = plane.random(0,255);
        greenColor = plane.random(0,255);
        blueColor = plane.random(0,255);




        sqr(300);
        sqr(150);
        sqr(75);
        sqr(37);
        sqr(18);




    }

    public void house(){
        sqr(300);
        plane.isTrail = false;
        tri(500);
        plane.isTrail = false;
        plane.turn(-90);
        plane.move(99);
        plane.turn(90);
        plane.move(45);
        plane.turn(90);
        plane.isTrail = true;
        plane.move(20);
        plane.turn(-90);
        plane.move(10);
        plane.turn(-90);
        plane.move(19);
        plane.isTrail = false;
        plane.move(100);

    }


    public void sqr(int size){
        plane.pausetime = 1;
        plane.startingAngle(90);
        plane.isTrail = true;
        plane.setColor(redColor,greenColor/2,blueColor);
        plane.move(size);
        plane.turn(90);
        plane.setColor(redColor,greenColor,blueColor/2);
        plane.move(size);
        plane.turn(90);
        plane.setColor(redColor/2,greenColor,blueColor);
        plane.move(size);
        plane.turn(90);
        plane.setColor(redColor,greenColor/3,blueColor/2);
        plane.move(size);
        plane.turn(90);


    }



    public void tri(int size){

        plane.isTrail = true;
        plane.startingAngle(0);
        plane.move(size);
        plane.turn(120);
        plane.move(size);
        plane.turn(120);
        plane.move(size);
        plane.turn(120);

    }


}


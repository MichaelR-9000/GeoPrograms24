import java.util.Random;

public class B3_HalfTheRed extends World {
    public int red;
    public int blue;
    public int green;
    int random;


    public void go() {
        plane.loadBackGround("Patrick&Sponegbob.jpg");
        plane.pausetime = 0;


        //plane.showBackGround();

        for (int y = 0; y < 450; y = y + 1) {
            for (int x = 200; x < 900; x = x + 1) {
                //plane.teleport(x * 2 - 400, y * 2 + 50);


                red = plane.howMuchRed();
                green = plane.howMuchGreen();
                blue = plane.howMuchBlue();


                plane.teleport(x, y);
                plane.setPixelColor(red / 2, green, blue);


                for (y = 0; y < 560; y = y + 1) {
                    for ( x = 5; x < 1000; x = x + 1) {
                        plane.teleport(x, y);


                        red = plane.howMuchRed();
                        green = plane.howMuchGreen();
                        blue = plane.howMuchBlue();
                        plane.setPixelColor(x / 5, y / 5, blue / 2);
                        plane.teleport(x + 2, y);


                        if (red >= 165 && green >= 135 && blue >= 227 && plane.xpos < 350) {
                            plane.setPixelColor(250, 0, 0);
                        } else {
                            plane.setPixelColor(green, green, blue);

                        }

                    }

                    /*plane.teleport(100, 100);
                    random = plane.random(0, 2);

                    if (random == 0) {
                        plane.circle(100);
                    } else {
                        plane.house(100);

                    }*/
                }


            }
        }
    }
}












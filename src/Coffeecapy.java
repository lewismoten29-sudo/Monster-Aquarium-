import java.awt.*;

public class Coffeecapy {

    //VARIABLE DECLARATION SECTION
    //Here's where you state which variables you are going to use.
    public String name;                //holds the name of the hero
    public int xpos;                //the x position
    public int ypos;                //the y position
    public int dx;                    //the speed of the hero in the x direction
    public int dy;                    //the speed of the hero in the y direction
    public int width;
    public int height;
    public boolean isAlive;
    public Rectangle hitbox;//a boolean to denote if the hero is alive or dead.
    public boolean isCrashing;


    // METHOD DEFINITION SECTION

    // Constructor Definition
    // A constructor builds the object when called and sets variable values.


    //This is a SECOND constructor that takes 3 parameters.  This allows us to specify the hero's name and position when we build it.
    // if you put in a String, an int and an int the program will use this constructor instead of the one above.
    public int randNum;
    public Coffeecapy(int pXpos, int pYpos) {
        xpos = pXpos;
        ypos = pYpos;
        dx =randNum;
        dy =randNum;
        width = 60;
        height = 60;
        isAlive = true;
        isCrashing = false;
        randNum = (int)(Math.random() * 3); // makes 3 random number that make diffrent dy & dx

        if (randNum == 0) {
            dx = 30;
            dy = 2;
        }


        if (randNum == 1) {
            dx = 40;
            dy = 2;

        }
        if (randNum == 2) {
            dx = 50;
            dy = 2;

        }
 
    } // constructor



    //The move method.  Everytime this is run (or "called") the hero's x position and y position change by dx and dy
    public void move() {
        bounce();
        hitbox = new Rectangle(xpos,ypos,width, height);

        xpos = xpos + dx;
        ypos = ypos + dy;

 
    }
    public void bounce(){
        if( xpos > 1000 ){
            dx = -1 * (dx);
        }

        if(xpos < 0){
            dx = -dx ;
        }
        if(ypos > 700){
            dy = -dy;
        }
        if(ypos < 0){
            dy = -dy;
        }


    }//end of bounce method
}







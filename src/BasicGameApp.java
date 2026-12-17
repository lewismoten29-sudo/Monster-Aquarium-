//Basic Game Application
//Version 2
// Basic Object, Image, Movement
// Astronaut moves to the right.
// Threaded

//K. Chun 8/2018

//*******************************************************************************
//Import Section
//Add Java libraries needed for the game
//import java.awt.Canvas;

//Graphics Libraries
import java.awt.Graphics2D;
import java.awt.image.BufferStrategy;
import java.awt.*;
import javax.swing.JFrame;
import javax.swing.JPanel;


//*******************************************************************************
// Class Definition Section

public class BasicGameApp implements Runnable {

   //Variable Definition Section
   //Declare the variables used in the program 
   //You can set their initial values too


	//
   //Sets the width and height of the program window
	final int WIDTH = 1000;
	final int HEIGHT = 700;

   //Declare the variables needed for the graphics
	public JFrame frame;
	public Canvas canvas;
   public JPanel panel;
   
	public BufferStrategy bufferStrategy;
	public Image cappyPic;
	public Image backgroundPic;
	public Image coffeePic;
	public Image coffeeBeanPic;

   //Declare the objects used in the program
   //These are things that are made up of more than one variable type
	private Coffeecapy cappy1;
	private coffee coffee1;
	private coffeeBean coffeeBean1;



   // Main method definition
   // This is the code that runs first and automatically
	public static void main(String[] args) {
		BasicGameApp ex = new BasicGameApp();   //creates a new instance of the game
		new Thread(ex).start();                 //creates a threads & starts up the code in the run( ) method  
	}


   // Constructor Method
   // This has the same name as the class
   // This section is the setup portion of the program
   // Initialize your variables and construct your program objects here.
	public BasicGameApp() {
      
      setUpGraphics();
       
      //variable and objects
      //create (construct) the objects needed for the game and load up 
		cappyPic = Toolkit.getDefaultToolkit().getImage("coffeecapy.png"); //load the picture
		cappy1 = new Coffeecapy(10,100);
		backgroundPic = Toolkit.getDefaultToolkit().getImage("background.jpg"); //load the picture
		coffeePic = Toolkit.getDefaultToolkit().getImage("coffee.png"); //load the picture
		coffee1 = new coffee(50,100);
		coffeeBeanPic = Toolkit.getDefaultToolkit().getImage("coffeeBean.png"); //load the picture
		coffeeBean1 = new coffeeBean(20,20);



	}// BasicGameApp()

   
//*******************************************************************************
//User Method Section


   // main thread
   // this is the code that plays the game after you set things up
	public void run() {

      //for the moment we will loop things forever.
		while (true) {

         moveThings();  //move all the game objects
         render();  // paint the graphics
         pause(20); // sleep for 10 ms
		}
	}


	public void moveThings()
	{
      //calls the move( ) code in the objects
		cappy1.move();
		coffee1.move();
		coffeeBean1.move();
		crashing();




	}
	//todo: make the crashing method
	public void crashing(){
		if (coffee1.hitbox.intersects(cappy1.hitbox)&& coffee1.isCrashing == false && cappy1.isAlive == true){
			//the coffee height increase
			coffee1.height = coffee1.height + 10; //coffee increases when cappy and coffee intersect
			coffee1.isCrashing = true;



		}
		if (!coffee1.hitbox.intersects(cappy1.hitbox)){	//if the coffee is not hitting the cappybara
			coffee1.isCrashing = false;
		}
		if (coffeeBean1.hitbox.intersects(coffee1.hitbox)&& coffee1.isCrashing == false && coffee1.isAlive == true){
			coffeeBean1.isAlive = false;
			//todo: make one of the characters not appear

		}
		if (!coffee1.hitbox.intersects(coffeeBean1.hitbox)){	//if the coffee is not hitting the cappybara

		}
		if (coffeeBean1.hitbox.intersects(coffee1.hitbox)&& coffee1.isCrashing == false && coffee1.isAlive == true) {
			System.out.println("crash");
			//bounce when they hit one another
			coffeeBean1.dx = -coffeeBean1.dx;
			coffeeBean1.dx = -coffeeBean1.dx;
			coffee1.dy = -coffee1.dy;
			coffee1.dy = -coffee1.dy;
		}
	}//end of crashing method


   //Pauses or sleeps the computer for the amount specified in milliseconds
   public void pause(int time ){
   		//sleep
			try {
				Thread.sleep(time);
			} catch (InterruptedException e) {

			}
   }

   //Graphics setup method
   private void setUpGraphics() {
      frame = new JFrame("Application Template");   //Create the program window or frame.  Names it.
   
      panel = (JPanel) frame.getContentPane();  //sets up a JPanel which is what goes in the frame
      panel.setPreferredSize(new Dimension(WIDTH, HEIGHT));  //sizes the JPanel
      panel.setLayout(null);   //set the layout
   
      // creates a canvas which is a blank rectangular area of the screen onto which the application can draw
      // and trap input events (Mouse and Keyboard events)
      canvas = new Canvas();  
      canvas.setBounds(0, 0, WIDTH, HEIGHT);
      canvas.setIgnoreRepaint(true);
   
      panel.add(canvas);  // adds the canvas to the panel.
   
      // frame operations
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //makes the frame close and exit nicely
      frame.pack();  //adjusts the frame and its contents so the sizes are at their default or larger
      frame.setResizable(false);   //makes it so the frame cannot be resized
      frame.setVisible(true);      //IMPORTANT!!!  if the frame is not set to visible it will not appear on the screen!
      
      // sets up things so the screen displays images nicely.
      canvas.createBufferStrategy(2);
      bufferStrategy = canvas.getBufferStrategy();
      canvas.requestFocus();
      System.out.println("DONE graphic setup");
   
   }


	//paints things on the screen using bufferStrategy
	private void render() {
		Graphics2D g = (Graphics2D) bufferStrategy.getDrawGraphics();
		g.clearRect(0, 0, WIDTH, HEIGHT);

      //draw the image of the coffeecappy, the coffee cup, and the coffee bean
		g.drawImage(backgroundPic, 0, 0, WIDTH, HEIGHT, null);
		g.drawImage(cappyPic, cappy1.xpos, cappy1.ypos, cappy1.width, cappy1.height, null);
		g.drawImage(coffeePic, coffee1.xpos, coffee1.ypos , coffee1.width, coffee1.height, null);
		g.drawImage(coffeeBeanPic, coffeeBean1.xpos, coffeeBean1.ypos , coffeeBean1.width, coffeeBean1.height, null);



		g.dispose();

		bufferStrategy.show();
	}
}
//Defining global variables
float PIvalue;
int scene = 1;
int stage = 0;
int playerNum = 1;
int deaths = 0;
int winRectX = 1920;
String winner;
color winColor;

int xIn = -590;
int xIn2 = 590;
int yIn = -300;
int yIn2 = 300;

int xOut = 0;
int xOut2 = 0;
int yOut = 0;
int yOut2 = 0;

boolean alive1 = true;
boolean alive2 = true;
boolean alive3 = true;
boolean alive4 = true;

//Player controls variables
boolean left1 = false;
boolean right1 = false;
boolean up1 = false;

boolean left2 = false;
boolean right2 = false;
boolean up2 = false;

boolean left3 = false;
boolean right3 = false;
boolean up3 = false;

boolean left4 = false;
boolean right4 = false;
boolean up4 = false;

//Creating the fonts
PFont times = createFont("Times", 100, true);
PFont serif = createFont("serif", 50, true);

//Creating the Images
PImage titleLogo = loadImage("Super_Smash_Moles_Logo.png");
PImage moleIcon = loadImage("Super_Smash_Mole_Icon.png");

PImage s1 = loadImage("VGD_Project_Stage_1.png");
PImage s2 = loadImage("VGD_Project_Stage_2.png");
PImage s3 = loadImage("VGD_Project_Stage_3.png");
PImage s4 = loadImage("VGD_Project_Stage_4.png");
PImage s5 = loadImage("VGD_Project_Stage_5.png");

PImage keyImageA = loadImage("icons8-a-key-96.png");
PImage keyImageW = loadImage("icons8-w-key-96.png");
PImage keyImageD = loadImage("icons8-d-key-96.png");
PImage keyImageE = loadImage("icons8-e-key-96.png");

PImage keyImageF = loadImage("icons8-f-key-96.png");
PImage keyImageT = loadImage("icons8-t-key-96.png");
PImage keyImageH = loadImage("icons8-h-key-96.png");
PImage keyImageY = loadImage("icons8-y-key-96.png");

PImage keyImageJ = loadImage("icons8-j-key-96.png");
PImage keyImageI = loadImage("icons8-i-key-96.png");
PImage keyImageL = loadImage("icons8-l-key-96.png");
PImage keyImageO = loadImage("icons8-o-key-96.png");

PImage keyImageLeft = loadImage("icons8-left-button-96.png");
PImage keyImageUp = loadImage("icons8-up-button-96.png");
PImage keyImageRight = loadImage("icons8-right-button-96.png");
PImage keyImageShift = loadImage("icons8-shift-96.png");

//Creating the objects
//Buttons
button playButton = new button();
button instructionsButton = new button();
button quitButton = new button();
button backButton1 = new button();
button backButton2 = new button();
button backButton3 = new button();

button qYes = new button();
button qNo = new button();

button stage1 = new button();
button stage2 = new button();
button stage3 = new button();
button stage4 = new button();
button stage5 = new button();
button select = new button();

button pButton1 = new button();
button pButton2 = new button();
button pButton3 = new button();

button reset = new button();
button fight = new button();

//Creating the Arrays
Platform [] platforms1;
Platform [] platforms2;
Platform [] platforms3;
Platform [] platforms4;
Platform [] platforms5;

Sprite [] sprites;

void setup(){
  size(1280, 600);
  frameRate(80);
  smooth(8);
  textAlign(CENTER, CENTER);
  rectMode(CENTER);
  imageMode(CENTER);

  //Setting up the platforms
  //Stage 1
  platforms1 = new Platform[0]; //Platfrom array with 1 platforms (starts from 0)
  platforms1[0] = new Platform(290, 362.5, 700, 25, 20, 20, 100, 100);

  //Stage 2
  platforms2 = new Platform[3];
  platforms2[0] = new Platform(290, 362.5, 700, 25, 20, 20, 100, 100);
  platforms2[1] = new Platform(352.5, 275, 175, 20, 7, 7, 7, 7);
  platforms2[2] = new Platform(552.5, 190, 175, 20, 7, 7, 7 ,7);
  platforms2[3] = new Platform(752.5, 275, 175, 20, 7, 7, 7, 7);

  //Stage 3
  platforms3 = new Platform[3];
  platforms3[0] = new Platform(165, 310, 250, 30, 7, 7, 7, 7);
  platforms3[1] = new Platform(515, 385, 250, 30, 7, 7, 7, 7);
  platforms3[2] = new Platform(565, 205, 150, 30, 7, 7, 7, 7);
  platforms3[3] = new Platform(865, 310, 250, 30, 7, 7, 7, 7);

  //Stage 4
  platforms4 = new Platform[2];
  platforms4[0] = new Platform(-250, 287.5, 550, 25, 7, 7, 7, 7);
  platforms4[1] = new Platform(980, 287.5, 550, 25, 7, 7, 7, 7);
  platforms4[2] = new Platform(452.5, 350, 375, 10, 7, 7, 7, 7);

  //Stage 5
  platforms5 = new Platform[9];
  platforms5[0] = new Platform(340, 575, 600, 50, 7, 7, 7, 7);
  platforms5[1] = new Platform(-200, 285, 400, 30, 7, 7, 7, 7);
  platforms5[2] = new Platform(1080, 285, 400, 30, 7, 7, 7, 7);
  platforms5[3] = new Platform(540, 485, 200, 30, 7, 7, 7, 7);
  platforms5[4] = new Platform(300, 385, 200, 30, 7, 7, 7, 7);
  platforms5[5] = new Platform(770, 385, 200, 30, 7, 7, 7, 7);
  platforms5[6] = new Platform(540, 285, 200, 30, 7, 7, 7, 7);
  platforms5[7] = new Platform(540, 85, 200, 30, 7, 7, 7, 7);
  platforms5[8] = new Platform(300, 185, 200, 30, 7, 7, 7, 7);
  platforms5[9] = new Platform(770, 185, 200, 30, 7, 7, 7, 7);

  //Setting up the players/balls
  sprites = new Sprite[3];
  sprites[0] = new Sprite(511.5, 300, color(200, 100, 100), color(220, 100, 100), 1);
  sprites[1] = new Sprite(736.5, 300, color(100, 100, 200), color(100, 100, 220), 2);
  sprites[2] = new Sprite(586.5, 300, color(110, 175, 110), color(110, 195, 110), 3);
  sprites[3] = new Sprite(661.5, 300, color(245, 245, 100), color(255, 255, 100), 4);

}

void draw(){
/*
      ---------- Scene 1: Title Screen ----------
*/
  if (scene == 1){
    cycleBackground();
    titleScreen();
  } 

/*
      ---------- Scene 2: Instructions Menu ----------
*/    
  else if(scene == 2){
    //Background and border
    background(75);
    border();

    //Title and instructions 
    instructionsText();

    //Controls
    playerControls();

    //Back button
    textSize(30);
    backButton1.create(105, 65, 160, 60, color(200, 100, 100), 1, "Back");
    backButton1.back(43, 65, 60, 48, 82);
  }

/*
      ---------- Scene 3: Quit Game screen ----------
*/    
  else if(scene == 3){
    //Exit Window
    exitWindow();

    //No
    qNo.create(width/2 + 110, height/2 + 20, 100, 50, color(200, 100, 100), 1, "No");

    //Yes
    qYes.create(width/2 - 110, height/2 + 20, 100, 50, color(100, 200, 100), 0, "Yes");
    if (scene == 0){
      background(0);
      exit();
    }

  }

/*
      ---------- Scene 4: Stage Selection  ----------
*/    
  else if(scene == 4){

    //Background and border
    background(171, 154, 114);
    border();

    //Title
    textSize(70);
    fill(0);
    text("Choose Your Battlefield", width/2, 60);

    //Stage 1
    stage1.stageButton(427, 200, 250, 150, 1, s1);

    //Stage 2
    stage2.stageButton(853, 200, 250, 150, 2, s2);

    //Stage 3
    stage3.stageButton(280, 450, 250, 150, 3, s3);

    //Stage 4
    stage4.stageButton(640, 450, 250, 150, 4, s4);

    //Stage 5
    stage5.stageButton(1000, 450, 250, 150, 5, s5);

    //Back button
    textSize(30);
    backButton2.create(105, 65, 160, 60, color(200, 100, 100), 1, "Back");
    backButton2.back(43, 65, 60, 48, 82);
  } 

/*
    ---------- Scene 5: Player Selection  ----------
*/
  else if (scene == 5){
    //Background and Border
    background(171, 154, 114);
    border();

    //Reset player variables
    playersPicked = 0;

    //Title
    textSize(100);
    text("Player Selection", width/2, 100);

    //Side Text
    textSize(40);
    text("Number of\nPlayers:", 175, 235);
    text("Player\nColor:", 175, 400);

    //Player Number Selecter
    strokeWeight(2);
    rect(750, 235, 800, 125);
    pButton1.playerNumPicker(483.33, 235, 266.66, 125, color(210), 2, "2");
    pButton2.playerNumPicker(750, 235, 266.66, 125, color(210), 3, "3");
    pButton3.playerNumPicker(1016.66, 235, 266.66, 125, color(210), 4, "4"); 

    //Back button
    textSize(30);
    backButton3.create(105, 125, 160, 60, color(200, 100, 100), 4, "Back");
    backButton3.back(43, 125, 60, 108, 142);

/*
    ---------- Scene 6: Ball Selection Part 2 ----------
*/
  } else if(scene == 6){
    if (playerNum == 2){

      //Ball 1
      playerSelectionDisplay(427, 400, 100, 100, color(200, 100, 100), "Player 1");

      //Ball 2
      playerSelectionDisplay(853, 400, 100, 100, color(100, 100, 200), "Player 2");

    } else if (playerNum == 3){
      //Ball 1
      playerSelectionDisplay(320, 400, 100, 100, color(200, 100, 100), "Player 1");

      //Ball 2
      playerSelectionDisplay(640, 400, 100, 100, color(100, 100, 200), "Player 2");

      //Ball 3
      playerSelectionDisplay(960, 400, 100, 100, color(110, 175, 110), "Player 3");

    } else if (playerNum == 4){
      //Ball 1
      playerSelectionDisplay(256, 400, 100, 100, color(200, 100, 100), "Player 1");

      //Ball 2
      playerSelectionDisplay(512, 400, 100, 100, color(100, 100, 200), "Player 2");

      //Ball 3
      playerSelectionDisplay(768, 400, 100, 100, color(110, 175, 110), "Player 3");

      //Ball 4
      playerSelectionDisplay(1024, 400, 100, 100, color(225, 225, 100), "Player 4"); 
    }

    //Fight Button
    pushStyle();
    textFont(serif);
    fight.create(width/2, 525, 200, 80, color(225, 80, 80), 7, "FIGHT");
    popStyle();

    //Reset Button
    textSize(22);
    reset.create(105, 65, 160, 60, color(220, 200, 100), 5, "Reset Options");

    //Back button
    textSize(30);
    backButton3.create(105, 125, 160, 60, color(200, 100, 100), 4, "Back");
    backButton3.back(43, 125, 60, 108, 142);

/*
    ---------- Scene 7: Stage + Gameplay  ----------
*/
  } else if(scene == 7){
    pushStyle();
    if (stage == 1){
      //Stage 1
      background(255);
      platforms1[0].display();

      //Make the platform look taller
      rect(290, 362.5, 700, 175, 7, 7, 100, 100);

      //Displaying all of the player characters
      for (int i = 0; i < playerNum; i++){
        sprites[i].update();
        sprites[i].display();
      }

      //Checking if the players/balls are intersecting with the platforms
      for (int spriteNum = 0; spriteNum < playerNum; spriteNum++){
        for (int i = 0; i < platforms1.length /* The length of the platforms1 array*/; i++){
          //If a player is on a platform, then have them land on it
          if (platIntersect(sprites[spriteNum], platforms1[i] /*Whichever platform is being checked in this instance of the loop*/)){
            sprites[spriteNum].land(platforms1[i].y);
            break;
          } else {
            //Otherwise, they aren't connected to a platform
            sprites[spriteNum].connected = false;
          }
        }
      }

    } else if(stage == 2){
      //Stage 2
      background(200);

      for (int i = 0; i < platforms2.length /* The length of the platforms array*/; i++) {
        platforms2[i].display(); //Displaying all platform objects in the array
      }

      //Make the main platform look taller
      rect(290, 362.5, 700, 175, 7, 7, 100, 100);

      //Displaying all of the player characters
      for (int i = 0; i < playerNum; i++){
        sprites[i].update();
        sprites[i].display();
      }

      //Checking if the players/balls are intersecting with the platforms
      for (int spriteNum = 0; spriteNum < playerNum; spriteNum++){
        for (int i = 0; i < platforms2.length; i++){
          //If a player is on a platform, then have them land on it
          if (platIntersect(sprites[spriteNum], platforms2[i])){
            sprites[spriteNum].land(platforms2[i].y);
            break;
          } else {
            //Otherwise, they aren't connected to a platform
            sprites[spriteNum].connected = false;
          }
        }
      }

    } else if (stage == 3){
      background(200, 170, 170);

      //Displaying all platform objects in this array
      for (int i = 0; i < platforms3.length; i++){
        platforms3[i].display();         
      }

      //Displaying all of the player characters
      for (int i = 0; i < playerNum; i++){
        sprites[i].update();
        sprites[i].display();
      }

      //Checking if the players/balls are intersecting with the platforms
      for (int spriteNum = 0; spriteNum < playerNum; spriteNum++){
        for (int i = 0; i < platforms3.length; i++){
          //If a player is on a platform, then have them land on it
          if (platIntersect(sprites[spriteNum], platforms3[i])){
            sprites[spriteNum].land(platforms3[i].y);
            break;
          } else {
            //Otherwise, they aren't connected to a platform
            sprites[spriteNum].connected = false;
          }
        }
      }

    } else if (stage == 4){
      background(170, 200, 170);

      //Displaying all platform objects in this array
      for (int i = 0; i < platforms4.length; i++){
        platforms4[i].display(); 
      }
      //Make the middle platform look tall
      rect(452.5, 350, 375, 250, 7, 7, 0, 0);

      //Displaying all of the player characters
      for (int i = 0; i < playerNum; i++){
        sprites[i].update();
        sprites[i].display();
      }

      //Checking if the players/balls are intersecting with the platforms
      for (int spriteNum = 0; spriteNum < playerNum; spriteNum++){
        for (int i = 0; i < platforms4.length; i++){
          //If a player is on a platform, then have them land on it
          if (platIntersect(sprites[spriteNum], platforms4[i])){
            sprites[spriteNum].land(platforms4[i].y);
            break;
          } else {
            //Otherwise, they aren't connected to a platform
            sprites[spriteNum].connected = false;
          }
        }
      }

    } else if (stage == 5){
      background(170, 170, 200);

      //Displaying all platform objects in this array
      for (int i = 0; i < platforms5.length; i++){
        platforms5[i].display(); 
      }

      //Displaying all of the player characters
      for (int i = 0; i < playerNum; i++){
        sprites[i].update();
        sprites[i].display();
      }

      //Checking if the players/balls are intersecting with the platforms
      for (int spriteNum = 0; spriteNum < playerNum; spriteNum++){
        for (int i = 0; i < platforms5.length; i++){
          //If a player is on a platform, then have them land on it
          if (platIntersect(sprites[spriteNum], platforms5[i])){
            sprites[spriteNum].land(platforms5[i].y);
            break;
          } else {
            //Otherwise, they aren't connected to a platform
            sprites[spriteNum].connected = false;
          }
        }
      }
    }
    deathCheck();
    if (deaths == (playerNum - 1)){
      scene = 8;
    }
    popStyle();
/*
      ---------- Scene 8: Win Screen + Restart ----------
*/
  } else if(scene == 8){
    noStroke();
    fill(winColor);
    rect(winRectX, height/2, width, 300);
    if (winRectX != width/2){
      winRectX -= 20;
    }
    pushStyle();
    fill(0);
    textFont(times);
    text(winner + "Wins!", winRectX, 300);
    popStyle();

    textSize(20);
    fill(0);
    text("Press enter to return \nto stage selection", winRectX + 500, 400); 

  }
}


/*
      ---------- Key Control Functions ----------
*/
//If a control key is pressed, it makes that control true
void keyPressed(){
  switch(keyCode){
    //Player 1
    case 65: //A
      left1 = true;
      break;
    case 87: //W
      up1 = true;
      break;
    case 68: //D
      right1 = true;
      break;
    case 69: //E - The attack
        for (int i = 0; i < sprites.length; i++){
          if (i != 0 && ballIntersect(sprites[0], sprites[i])){
            if (sprites[0].x <= sprites[i].x){
              sprites[i].speedX += (sprites[i].damage / 7);
              sprites[i].speedY -= (sprites[i].damage / 7);
            } else if(sprites[0].x >= sprites[i].x){
              sprites[i].speedX -= (sprites[i].damage / 7);
              sprites[i].speedY -= (sprites[i].damage / 7);
            }
            sprites[i].damage += round(random(5, 10));
          }
        }
        break;

    //Player 2
    case 37: //Left Arrow
      left2 = true;
      break;
    case 38: //Up Arrow
      up2 = true;
      break;
    case 39: //Right Arrow
      right2 = true;
      break;
    case 16: //Shift - The attack 
      for (int i = 0; i < sprites.length; i++){
          if (i != 1 && ballIntersect(sprites[1], sprites[i])){
            if (sprites[1].x <= sprites[i].x){
              sprites[i].speedX += (sprites[i].damage / 7);
              sprites[i].speedY -= (sprites[i].damage / 7);
            } else if(sprites[1].x >= sprites[i].x){
              sprites[i].speedX -= (sprites[i].damage / 7);
              sprites[i].speedY -= (sprites[i].damage / 7);
            }
            sprites[i].damage += round(random(5, 10));
          }
        }
        break;

    //Player 3
    case 70: //F
      left3 = true;
      break;
    case 84: //T
      up3 = true;
      break;
    case 72: //H
      right3 = true;
      break;
    case 89: // Y - The attack
      for (int i = 0; i < sprites.length; i++){
          if (i != 2 && ballIntersect(sprites[2], sprites[i]) && playerNum >= 3){
            if (sprites[2].x <= sprites[i].x){
              sprites[i].speedX += (sprites[i].damage / 7);
              sprites[i].speedY -= (sprites[i].damage / 7);
            } else if(sprites[2].x >= sprites[i].x){
              sprites[i].speedX -= (sprites[i].damage / 7);
              sprites[i].speedY -= (sprites[i].damage / 7);
            }
            sprites[i].damage += round(random(5, 10));
          }
        }
        break;

    //Player 4
    case 74: //J
      left4 = true;
      break;
    case 73: //I
      up4 = true;
      break;
    case 76: //L
      right4 = true;
      break;
    case 79: //O - The attack
      for (int i = 0; i < sprites.length; i++){
          if (i != 3 && ballIntersect(sprites[3], sprites[i]) && playerNum == 4){
            if (sprites[3].x <= sprites[i].x){
              sprites[i].speedX += (sprites[i].damage / 7);
              sprites[i].speedY -= (sprites[i].damage / 7);
            } else if(sprites[3].x >= sprites[i].x){
              sprites[i].speedX -= (sprites[i].damage / 7);
              sprites[i].speedY -= (sprites[i].damage / 7);
            }
            sprites[i].damage += round(random(5, 10));
          }
        }
        break;

    }
  if (scene == 8 && winRectX == width/2 && keyCode == 10){
    //Changing to stage selection scene
    scene = 4;

    //Resetting deaths and win screen
    deaths = 0;
    winRectX = 1920;
    alive1 = true;
    alive2 = true;
    alive3 = true;
    alive4 = true;

    //Reseting the balls' x and y positions
    sprites[0] = new Sprite(511.5, 300, color(200, 100, 100), 1);
    sprites[1] = new Sprite(736.5, 300, color(100, 100, 200), 2);
    sprites[2] = new Sprite(586.5, 300, color(100, 200, 100), 3);
    sprites[3] = new Sprite(661.5, 300, color(225, 225, 100), 4);

  }
}

//If a control key is released, it makes that control false
void keyReleased(){
  switch(keyCode){
    //Player 1
    case 65: //A
      left1 = false;
      break;
    case 87: //W
      up1 = false;
      break;
    case 68: //D
      right1 = false;
      break;

    //Player 2
    case 37: //Left Arrow
      left2 = false;
      break;
    case 38: //Up Arrow
      up2 = false;
      break;
    case 39: //Right Arrow
      right2 = false;
      break;

    //Player 3
    case 70: //F
      left3 = false;
      break;
    case 84: //T
      up3 = false;
      break;
    case 72: //H
      right3 = false;
      break;

    //Player 4
    case 74: //J
      left4 = false;
      break;
    case 73: //I
      up4 = false;
      break;
    case 76: //L
      right4 = false;
      break;

   }
} 



/*
        ---------- Modulizing the Code ----------
*/

void cycleBackground(){
  pushStyle();  //Makes this part its own style

  //The Color-cycle background
  PIvalue = TWO_PI * (millis()%100000)/100000.0; // over every 10000 milliseconds, the PIvalue slowly increases
  hue = sin(PIvalue); //Cycles the colors
  colorMode(HSB, 2.0);//Lets the colors be cycled by one variable
  background(hue+1, 2, 2);

  //Border
  border();
  popStyle();   //Resets the style
}

void titleScreen(){
  //The title image
  pushStyle();
  ellipseMode(CENTER);

  int platX = width/2;
  int platY = 450;

  //Platform
  stroke(255);
  fill(0);
  strokeWeight(10);
  rect(platX, platY, width*(3/5), 200, 10, 10, 150, 150);
  strokeWeight(5);
  stroke(0);

  //Ball 1
  fill(200, 100, 100);
  ellipse(platX - 75, platY - 140, 100, 100);
  image(moleIcon, platX - 75, platY - 135, 110, 110);

  //Shockwave
  noStroke();
  int w = 50;
  int h = 75;
  for (int i = 0; i < 6; i++) {
    w -= 10;
    h -= 10; 
    fill(200-w, 200);
    ellipse(platX - 40, platY - 140, w, h);
  }

  //Acceleration shape
  fill(255);
  stroke(255);
  beginShape();
  vertex(platX + 37, platY - 180);
  vertex(platX + 120, platY - 195);
  vertex(platX + 80, platY - 165);
  vertex(platX + 160, platY - 140);
  vertex(platX + 80, platY - 115);
  vertex(platX + 120, platY - 85);
  vertex(platX + 37, platY - 100);
  endShape();

  //Ball 2
  stroke(0);
  fill(100, 100, 200);
  ellipse(platX + 10, platY - 140, 100, 100);
  image(moleIcon, platX + 10, platY - 135, 110, 110);

  //The Title
  image(titleLogo, width/2, 130, 700, 200);

  //Mole Day Project Avagadro's Number Inclusion
  fill(0);
  textSize(45);
  text("v6.02 × 10²³", 1125, 50);
  textSize(15);
  text("In memory of Lorenzo Romano\nAmedeo Carlo Avogadro,\nconte di Quaregna e Cerreto", 1125, 100);

  //The buttons
  //Menu Button
  textSize(24);
  instructionsButton.create(platX, platY, 140, 50, color(100, 100, 200), 2, "How to Play");

  //Quit Game Button
  textSize(26);
  quitButton.create(platX + 160, platY, 140, 50, color(200, 100, 100), 3, "Quit Game");

  //Play Button
  textSize(30);
  playButton.create(platX - 160, platY, 140, 50, color(100, 200, 100), 4, "Play");

  popStyle();
}

void instructionsText(){
  //Title
  fill(255);
  textSize(100);
  text("How to Play", width/2, 75);

  //Description
  textSize(24);
  text("Choose a battlefield, and then the amount of players. Each player has a different set of controls \n(as shown below). The percent above each player is how much damage they've taken. Each attack does a random \namount of damage between 5% and 10%, and launches the target backwards. The more damage a player takes, the \nfarther they are knocked back. Knock all of the other players off of the screen and be the last one standing to win.\nUseful Tip: If you hit the bottom or side of a platform, you will be sent to the top of it. \nIf you go through the bottom, you get a small boost. If it is a tall platform, you will not be sent to the top.", width/2, 222);
}

void playerControls(){
  //Player 1
  textSize(30);
  text("Player 1", 230, 340);

  textSize(20);
  text("Move\nLeft", 160, 535);
  image(keyImageA, 160, 480, 80, 80);

  text("Jump", 230, 375);
  image(keyImageW, 230, 420, 80, 80);

  text("Move\nRight", 300, 535);
  image(keyImageD, 300, 480, 80, 80);

  textSize(11);
  text("Attack (when next \nto a player)", 305, 370);
  image(keyImageE, 300, 415, 70, 70);

  //Player 2
  textSize(30);
  text("Player 2", 500, 340);

  textSize(20);
  text("Move\nLeft", 430, 535);
  image(keyImageLeft, 430, 480, 80, 80);

  text("Jump", 500, 375);
  image(keyImageUp, 500, 420, 80, 80);

  text("Move\nRight", 570, 535);
  image(keyImageRight, 570, 480, 80, 80);

  textSize(11);
  text("Shift Key - Attack \n(when next to a player)", 585, 370);
  image(keyImageShift, 570, 415, 70, 70);

  //Player 3
  textSize(30);
  text("Player 3", 780, 340);

  textSize(20);
  text("Move\nLeft", 710, 535);
  image(keyImageF, 710, 480, 80, 80);

  text("Jump", 780, 375);
  image(keyImageT, 780, 420, 80, 80);

  text("Move\nRight", 850, 535);
  image(keyImageH, 850, 480, 80, 80);

  textSize(11);
  text("Attack (when next \nto a player)", 855, 370);
  image(keyImageY, 850, 415, 70, 70);

  //Player 4
  textSize(30);
  text("Player 4", 1050, 340);

  textSize(20);
  text("Move\nLeft", 980, 535);
  image(keyImageJ, 980, 480, 80, 80);

  text("Jump", 1050, 375);
  image(keyImageI, 1050, 420, 80, 80);

  text("Move\nRight", 1120, 535);
  image(keyImageL, 1120, 480, 80, 80);

  textSize(11);
  text("Attack (when next \nto a player)", 1125, 373);
  image(keyImageO, 1120, 415, 70, 70);
}

void exitWindow(){
  //Exit Window
  stroke(0);
  strokeWeight(15);
  fill(255);
  rect(width/2, height/2, width * (3/5), height * (2/5), 50);

  //Text
  textSize(42);
  fill(0);
  text("Are you sure you want to quit?", width/2, height/2 - 85);
}



/*
          -----Other Functions-----
*/
//Sets the black border around the non-stage screens
void border(){
  noFill();
  stroke(0);
  strokeWeight(20);
  rect(width/2, height/2, width, height);
}

//Creates the player icons on the player selection screen
void playerSelectionDisplay(int x, int y, int w, int h, color c, String message){
    pushStyle();
    textAlign(CENTER, CENTER);
    ellipseMode(CENTER);
    noFill();
    stroke(0);
    strokeWeight(1);
    rect(x, y, w, h);

    textSize(20);
    text(message, x, y + 65);

    fill(c);
    noStroke();
    ellipse(x, y, w - w/5, h - h/5);
    popStyle();
}

//Checks if the platform is intersecting with the sprite
boolean platIntersect(Sprite r1, Platfrom r2){
  float distanceX = (r1.x + r1.w/2) - (r2.x + r2.w/2);
  float distanceY = (r1.y + r1.h/2) - (r2.y + r2.h/2);
  //You can use dot notation to acess a variable of a specific option; ex. object.xPos
  float combinedHalfW = r1.w/2 + r2.w/2;
  float combinedHalfH = r1.h/2 + r2.h/2;

  //Check for intersection on the x-axis
  if (abs(distanceX) < combinedHalfW){
    //Check for intersection on the y-axis
    if (abs(distanceY) < combinedHalfH){
      //They are interesecting
      return true;
    } 
  }  
}

//Checks if two balls are intersecting
boolean ballIntersect(Sprite b1, Sprite b2){
  float distanceX = (b1.x + b1.w/2) - (b2.x + b2.w/2);
  float distanceY = (b1.y + b1.h/2) - (b2.y + b2.h/2);

  float combinedHalfW = b1.w/2 + b2.w/2;
  float combinedHalfH = b1.h/2 + b2.h/2;

  //Check for intersection on the x-axis
  if (abs(distanceX) < combinedHalfW){
    //Check for intersection on the y-axis
    if (abs(distanceY) < combinedHalfH){
      //They are interesecting
      return true;
    } 
  }  
}


void deathCheck(){
  //Checks if players die
  for (int i = 0; i < playerNum; i++){
    if (sprites[i].x < -25 || sprites[i].x > 1305 || sprites[i].y > 600){
      if (i == 0 && alive1 == true){
        deaths++
        alive1 = false;
      } 
      if (i == 1 && alive2 == true){
        deaths++
        alive2 = false;
      } 
      if (i == 2 && alive3 == true){
        deaths++
        alive3 = false;
      } 
      if (i == 3 && alive4 == true){
        deaths++
        alive4 = false;
      }
    }
    //If there is only one player left, the living player the winner
    if (deaths == (playerNum - 1)){
      if (alive1){
        winner = "Player 1";
        winColor = color(225, 0, 0, 150);
      } else if (alive2){
        winner = "Player 2";
        winColor = color(0, 0, 255, 150);
      } else if (alive3){
        winner = "Player 3";
        winColor = color(0, 225, 0, 150);
      } else if (alive4){
        winner = "Player 4";
        winColor = color(225, 225, 0, 150);
      }
    }
  }
}




/*
        ---------- Creating the Classes ----------
*/
class button {
  //intialize the variables in the class
  button(){
    int x; 
    int y;
    int w;
    int h;
    int p;

    color c;

    String message;
    String img;
    String b;

    int bx;
    int by;
    int bx2;
    int by2a;
    int by2b;
  }
    //A method that sets the position, size, and color of a button, puts text over it, and lets it change the scene 
  void create(x, y, w, h, c, s, message){
    pushStyle();

    fill(c);
    strokeWeight(5);
    rect(x, y, w, h, 10);

    fill(0);
    text(message, x, y);

    if (mouseX >= x - (w/2) && mouseX <= x + (w/2) && mouseY >= y - (h/2) && mouseY <= y + (h/2)){
      fill(c, 150);
      rect(x, y, w, h, 10);
      if (mousePressed){
        scene = s;
      }
    }
    popStyle();
  }

  void back(bx, by, bx2, by2a, by2b){
    pushStyle();
    stroke(0);
    strokeWeight(5);
    noFill();
    beginShape();
    vertex(bx2, by2a);
    vertex(bx, by);
    vertex(bx2, by2b);
    endShape();
    popStyle();
  }

  void stageButton(x, y, w, h, stageNum, img){
    pushStyle();

    noFill();
    stroke(0);
    strokeWeight(5);
    rect(x, y, w, h);

    image(img, x, y, w, h);

    if (mouseX >= x - (w/2) && mouseX <= x + (w/2) && mouseY >= y - (h/2) && mouseY <= y + (h/2)){
      fill(220, 220, 220, 150);
      rect(x, y, w, h);
      if (mousePressed){
        stage = stageNum;
        scene = 5;    
      }
    }
    popStyle();
  }

  void playerNumPicker(x, y, w, h, c, p, message){
    pushStyle();  

    fill(c);
    strokeWeight(1);
    rect(x, y, w, h);

    fill(0);
    text(message, x, y);

    if (mouseX >= x - (w/2) && mouseX <= x + (w/2) && mouseY >= y - (h/2) && mouseY <= y + (h/2)){
      fill(c, 150);
      strokeWeight(3);
      rect(x, y, w, h);
      if (mousePressed){
        playerNum = p;
        scene = 6;
      }
    }

    popStyle();  
  }
}

class Sprite {
  float x;
  float y;
  float w;
  float h;

  color fillColor;
  color strokeColor;

  float speedX;
  float speedY;

  boolean connected;
  float g; //gravity
  float a; //air resistance 
  float f; //friction

  int controlSet;

  int damage = 0;

  Sprite(float startX, float startY, color c, color sC, int controls){
    x = startX;
    y = startY;
    w = 32;
    h = 32;

    fillColor = c;
    strokeColor = sC;

    speedX = 0;
    speedY = 0;

    connected = false;
    g = 0.6; 
    a = 0.1; 
    f = 0.2; 

    controlSet = controls;
  }
  //When the control keys are pressed, move in the direction of the key
  void update(){
    if (controlSet == 1){
      if (left1){
        speedX = -4.3;
      } 
      if (right1){
        speedX = 4.3;
      } 

      if (up1 && connected){
        speedY = -12;
        connected = false;
      } 
    } else if (controlSet == 2){
      if (left2){
        speedX = -4.3;
      } 
      if (right2){
        speedX = 4.3;
      } 

      if (up2 && connected){
        speedY = -12;
        connected = false;
      }
    } else if (controlSet == 3){
      if (left3){
        speedX = -4.3;
      } 
      if (right3){
        speedX = 4.3;
      } 

      if (up3 && connected){
        speedY = -12;
        connected = false;
      }
    } else if (controlSet == 4){
      if (left4){
        speedX = -4.3;
      } 
      if (right4){
        speedX = 4.3;
      } 

      if (up4 && connected){
        speedY = -12;
        connected = false;
      }
    }

    //If the sprite is not touching the platform, then activate gravity
    if (!connected){
      speedY += g; // Applies gravity when not touching a platform
    }

    //Applies air resistance to the ball
    if (!connected && speedX > 0){
      speedX -= a;
    } else if (!connected && speedX < 0){
      speedX += a;
    } 

    //Applies friction to the ball
    if (connected && speedX > 0){
      speedX -= f;
    } else if (connected && speedX < 0){
      speedX += f;
    } 

    //Making sure that the sprite stops rather than slides forever
    if (abs(speedX) <= 0.2) {
      speedX = 0;
    }

    //Make the x and y change based on the arrow keys that are pressed
    x += speedX;
    y += speedY;
  }

  //Display the sprite
  void display(){
    ellipseMode(CORNER);
    fill(fillColor);
    strokeWeight(5);
    stroke(strokeColor);
    ellipse(x, y, w, h);
    image(moleIcon, x + w/2, y + h/2 + 1, w + 5, h + 5);
    textSize(20);
    text(damage + "%", x + w/2, y - 25);

  }

  //When the sprite is touching the platform, make it stop and rest on the platform  
  void land(float destY){
    speedY = 0;
    y = destY - h;
    connected = true;
  }
}

class Platform {
  float x;
  float y;
  float w;
  float h;

  Platform(float startX, float startY, float W, float H, float cA, float cB, float cC, float cD){
    x = startX;
    y = startY;
    w = W;
    h = H;
    c1 = cA;
    c2 = cB;
    c3 = cC;
    c4 = cD;
  }

  //Display the platform
  void display(){
    rectMode(CORNER);
    fill(0);
    strokeWeight(2);
    stroke(255);
    rect(x, y, w, h, c1, c2, c3, c4);
  }
}



 /*
To do list:
- Make a "hit enter to start" in the fight sequence 
- Add a transition function
- Add a dodge button (with limited uses)
*/
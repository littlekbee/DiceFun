/**
* Graphical Shut the Box
* @author Kiera C
**/

//import the libraries 
import javafx.application.Application;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.text.Font; 
import javafx.geometry.Pos; 
import javafx.scene.control.Button;
import javafx.scene.control.TextField;


public class GUIDriver extends Application {
    final static int WIDTH = 640;
    final static int HEIGHT = 500;

    public static void main(String[] args) {
        launch();
    }
    // variables needed throughout the program 
    static Button[] buttons = new Button[9]; //represents all the buttons 
    static Tile[] tile = new Tile[9]; //represents the different tiles using tile objects
    int rolledSum = 0; //the sum of the rolled dice
    int checkSum = 0; //the value that the user inputs 
    int player1Score = 0; //the first players score
    int player2Score = 0; //the second players score 
    int count = 1; //count of how many games have been played 
    boolean roll1; //whether or not one dice should be rolled or 2

    @Override
    //Create the new scene 
    public void start(Stage stage) {
        VBox screen = new VBox(10);
        screen.setAlignment(Pos.CENTER);
        //Change background colour to white 
        screen.setStyle("-fx-background-color: #A7C7E7");
        //Create the title 
        Label title = new Label("SHUT THE BOX");
        //Change title to white and bold 
        title.setStyle("-fx-text-fill: white; -fx-font-weight: bold;"); 

        //Create big font 
        Font bigFont = Font.font("Arial", 28);
        //Change title font 
        title.setFont(bigFont);
        //Create a small font 
        Font smallFont = Font.font("Arial", 20);

        //Indicate which player is playing 
        Label player = new Label("PLAYER 1");
        player.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        player.setFont(smallFont);

        //Create the row of buttons using an hbox 
        HBox btns = new HBox(10);
        btns.setAlignment(Pos.CENTER);

        //Add the buttons and tiles to matching indexes in two arrays 
        for (int i = 0; i < tile.length; i++){
            tile[i] = new Tile(i+1);
            Button btn = new Button(String.valueOf(i+1));
            //Set the button to white with black font 
            btn.setStyle("-fx-background-color: #FFFFFF; -fx-text-fill: black;");
            buttons[i] = btn; 
            btns.getChildren().add(btn); 
        }

        //Create a new hbox for the other buttons 
        HBox rolling = new HBox(10);
        rolling.setAlignment(Pos.CENTER);

        //button to roll the dies 
        Button roll = new Button("Roll 2 Die");
        //button to check once you have selected your tiles 
        Button check = new Button("Lock in");
        //button to indicate that you have finished the game 
        Button finish = new Button("Finish"); 


        HBox rolled = new HBox(10);
        rolled.setAlignment(Pos.CENTER);
        //indicate what number was rolled 
        Label rolledNum = new Label("Rolled: " + String.valueOf(rolledSum));
        rolled.getChildren().add(rolledNum);

        //new hbox to show the scores of both players 
        HBox scores = new HBox(10);
        scores.setAlignment(Pos.CENTER);
        Label score = new Label("Player 1 Score: " + String.valueOf(player1Score) + "; Player 2 Score: " + String.valueOf(player2Score));
        scores.getChildren().add(score);


        rolling.getChildren().addAll(roll, check, finish); 

        //when the button to roll is pressed 
        roll.setOnAction(e->{
            //set the variable that holds the rolled number to 0 
            rolledSum = 0; 
            //create a new dice object to get a rolled number 
            Die die1 = new Die();
            //add the roll to the rolled sum
            rolledSum += die1.getValue();
            //if the user is rolling two numbers 
            if(!roll1){
                //create another die object and add to the sum
                Die die2 = new Die();
                rolledSum += die2.getValue();
                
            }
            //update the text that states what the number rolled was 
            rolledNum.setText("Rolled: " + String.valueOf(rolledSum));
            //make the roll button disabled so that the user can't reroll until they put down numbers 
            roll.setDisable(true);
            //allow the users to lock in a number after rolling a number 
            check.setDisable(false); 
        });

        //create the action for the buttons when pressed 
        for (int i = 0; i < buttons.length; i++){
            final int index = i;
            //if the button is pressed 
            buttons[index].setOnAction(e->{
                tile[index].select(); 
                //make the corresponding tile selected using the .select() method in tile class 
                if (tile[index].getSelect()){  
                    //change the colour of the button to a periwinkle when pressed
                    buttons[index].setStyle("-fx-background-color: #CCCCFF; -fx-text-fill: black;");
                }
                else{
                    //else set it back to white 
                    buttons[index].setStyle("-fx-background-color: #FFFFFF; -fx-text-fill: black;");
                }
            });
        }

        //if the check button is pressed 
        check.setOnAction(e->{
            //change the check sum to 0 so that the user has selected 0 numbers 
            checkSum = 0;
            //loop through the tiles to check which are selected and add them to the sum of the values they've pressed 
            for (Tile t: tile){
                if (t.getSelect() && !t.getUsed()){
                    checkSum += t.getValue();
                }
            }
            //if they have selected the right sum that's equal to the rolled sum
            if (rolledSum == checkSum){
                //change all tiles that were selected to be disabled so they can't use it again and to used using the method in the tile class 
                for (int i = 0; i<tile.length; i++){
                    if (tile[i].getSelect() && !tile[i].getUsed()){
                        tile[i].used(); 
                        buttons[i].setDisable(true); 
                    }
                }
                //allow the user to roll the button and prevent them from pressing the check button again 
                roll.setDisable(false);
                check.setDisable(true);
                //check to see if tiles 7,8 and 9 have been used to change the roll to 1 die only
                if (tile[6].getUsed() && tile[7].getUsed() && tile[8].getUsed()){
                    roll.setText("Roll 1 Die"); 
                    roll1 = true; 
                }
            }

        });

        Scene scene = new Scene(screen, WIDTH, HEIGHT);
        //if the button for the finish is pressed 
        finish.setOnAction(e->{
            //increase the count to indicate that a game has been played 
            count++; 
            //loop through the tiles to add the remaining numbers to the players score 
            for (Tile t: tile){
                //for the first 5 games add to player 1
                if (!t.getUsed()&&count<=5){
                    player1Score += t.getValue(); 
                }
                //after 5 games add to player 2 
                else if (!t.getUsed()&&count>5){
                    player2Score += t.getValue();
                }
            }
            score.setText("Player 1 Score: " + String.valueOf(player1Score) + "; Player 2 Score " + String.valueOf(player2Score));
            //reset the buttons back to white and enabled 
            for (int i = 0; i < buttons.length; i++){
                buttons[i].setStyle("-fx-background-color: #FFFFFF; -fx-text-fill: black;");
                buttons[i].setDisable(false); 
                tile[i].reset(); 
            }
            //reset buttons 
            roll.setDisable(false);
            rolledNum.setText("Rolled: " + 0);
            roll1 = false; 
            roll.setText("Roll 2 Die");

            //change the text to player 2 when player 1 is done playing their rounds 
            if (count == 4){
                player.setText("PLAYER 2"); 
            }
            //once the second player is done playing change the scene to display the winner of the games 
            if (count == 11){
                //create a new game over vbox to display text 
                VBox gameOver = new VBox(10);
                gameOver.setStyle("-fx-background-color: #A7C7E7");
                gameOver.setAlignment(Pos.CENTER);
                //create text to show winner 
                Label winner; 
                //if the player 1 has a lower score than player 2 then they win 
                if (player1Score<player2Score){
                    //change the label to have the winner be player 1 
                    winner = new Label("Winner is Player 1");
                    winner.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
                    winner.setFont(bigFont);
                }
                //if player 1 and 2 have the same score then display it being a tie 
                else if(player1Score == player2Score){
                    winner = new Label("It's a TIE!");
                    winner.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
                    winner.setFont(bigFont);
                }
                //if player 2 has a lower score than player 2 is the winner 
                else{
                    winner = new Label("Winner is Player 2");
                    winner.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
                    winner.setFont(bigFont);
                }
                //add the gameover screen to the new scene and set the scene to that 
                gameOver.getChildren().add(winner);    
                scene.setRoot(gameOver); 

            }
        });

        //create the scene with the game objects: title, player, buttons, roll, scores etc.
        screen.getChildren().add(title);
        screen.getChildren().add(player);
        screen.getChildren().add(btns); 
        screen.getChildren().add(rolling); 
        screen.getChildren().add(rolled);
        screen.getChildren().add(scores);
        
        stage.setScene(scene);
        stage.show();
    }
}
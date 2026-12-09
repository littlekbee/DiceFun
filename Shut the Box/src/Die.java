/**
* Represents the dice to be rolled in the game 
**/

public class Die{
    private int numSides;
    private int value;

    /**
    * Creates the dice object with 6 sides and rolls it to get a random value 
    **/
    Die (){
        numSides = 6;
        roll();
    }

    /**
    * Rolls the dice and chooses a number between 1-6 as the rolled number
    **/
    public void roll(){
        value = (int) (Math.random()*numSides) + 1;
    }

    /**
    * Returns the value of the dice roll 
    * @return the value of the dice roll 
    **/ 
    public int getValue(){
        return value;
    }

    /**
    * Returns the value of the dice roll 
    * @return the value of the dice roll
    **/
    @Override 
    public String toString(){
        return ""+ value;
    }
}
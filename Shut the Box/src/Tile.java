/**
* Represents one of the numbered tiles (1-9). 
**/

public class Tile{
    //value is the number on the tile (1-9)
    private int value; 
    // selected is whether the tile has been pressed on by the user 
    private boolean selected;
    // down is whether the tile has been approved and used by the user 
    private boolean down; 

    /**
    * Creates a tile with the value (1-9)
    * @param v the value of the tile
    * @return the created tile object. 
    **/
    Tile (int v){
        value = v;
        selected = false;
        down = false; 
    }

    /**
    * Gets the value of the tile
    * @return the value of the title.  
    **/
    public int getValue(){
        return value; 
    }

    /**
    * Indicates that the tile has been selected  
    **/
    public void select(){
        selected = !selected;
    }
    
    /**
    * Indicates that the tile has been used
    **/
    public void used(){
        down = true; 
    }

    /**
    * Tells the program if the tile has been selected 
    * @return if the tile has been selected 
    **/
    public boolean getSelect(){
        return selected; 
    }

    /**
    * Tells the program if the tile has been used already. 
    * @return if the tile has been used 
    **/
    public boolean getUsed(){
        return down; 
    }

    /**
    * Resets the selected and used indicators to reset the game 
    **/
    public void reset(){
        selected = false;
        down = false; 
    }

    /**
    * Prints value of the tile 
    * @return value of the tile 
    **/
    @Override 
    public String toString(){
        return String.valueOf(value); 
    }
}
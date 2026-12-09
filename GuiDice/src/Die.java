public class Die{

    private int numSides;
    private int value;

    Die (){
        numSides = 6;
        value = 1;
    }

    Die (int n){
        numSides = n;
        value = 1;
    }

    public void roll(){
        value = (int) (Math.random()*numSides) + 1;
    }

    public int getValue(){
        return value;
    }

    public int getNumSides(){
        return numSides;
    }

    @Override 
    public String toString(){
        return ""+ value;
    }

    


}
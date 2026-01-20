class Tile{
    
    private char letter;
    private int value;
    
    public static void main(String[] args){
        Tile t = new Tile('Z', 10);
        Tile.printTile(t);
    }
    
    public Tile(char letter, int value){
        this.letter = letter;
        this.value = value;
    }
    
    public static void printTile(Tile t){
        System.out.println("Letter: " + t.getLetter() + ", Value: " + t.getValue());
    }
    
    public char getLetter(){
        return this.letter;
    }
    
    public int getValue(){
        return this.value;
    }
    
    public void setLetter(char letter){
        this.letter = letter;
    }
    
    public void setValue(int value){
        this.value = value;
    }
    
    public String toString(){
        return "" + letter + value;
    }
    
    public boolean equals(Tile that){
        return this.letter == that.getLetter() && this.value == that.getValue();
    }
}
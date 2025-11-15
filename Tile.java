public class Tile {
    private int posX;
    private int posY;
    private Minion occupant; // null if empty

    public Tile(int posX, int posY) {
        this.posX = posX;
        this.posY = posY;
        this.occupant = null;
    }
    
    public int getPosX(){
        return this.posX;
    }
    public int getPosY()
    {
        return this.posY;
    }
    
    public void setPosX(int x){
        this.posX = x;
    }
    public void setPosY(int y){
        this.posY = y;
    }

    public Minion getOccupant(){ return this.occupant; }
    public void setOccupant(Minion m){ this.occupant = m; }
    public boolean isOccupied(){ return this.occupant != null; }
}

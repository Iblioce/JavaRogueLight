public class Map {
    Tile[][] mapTiles;
    private int width;
    private int height;

    public Map(int x, int z){
        this.width = x;
        this.height = z;
        this.mapTiles = new Tile[width][height];
        for(int i=0; i<width; i++){
            for(int j=0; j<height; j++){
                this.mapTiles[i][j] = new Tile(i,j);
            }
        }
    }
    public void newMapSize(int width, int height){
        this.width = width;
        this.height = height;
        this.mapTiles = new Tile[width][height];
        for(int i=0; i<width; i++){
            for(int j=0; j<height; j++){
                this.mapTiles[i][j] = new Tile(i,j);
            }
        }
    }
    public int getWidth(){
        return this.width;
    }
    public int getHeight(){
        return this.height;
    }
    
}

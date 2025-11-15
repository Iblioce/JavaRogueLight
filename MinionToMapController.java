
import java.util.Random;

public class MinionToMapController{
    private Map map;
    private MinionList minionList;
    private MinionFactory minionFactory;

    public MinionToMapController(){
        this(new MinionFactory());
    }

    public MinionToMapController(MinionFactory factory){
        this.map = new Map(10,10); // Default map size 10x10
        this.minionList = new MinionList();
        this.minionFactory = factory;
    }
    public void setUpNewGame(int mapWidth, int mapHeight){
        this.map = new Map(mapWidth, mapHeight);
        this.minionList = new MinionList();
    }
    public void loadGame(Map map, MinionList minionList){
        this.map = map;
        this.minionList = minionList;
    }
    public Map getMap(){
        return this.map;
    }
    public MinionList getMinionList(){
        return this.minionList;
    }
    public void moveMinionToTile(Minion m, Tile t){
        // Remove minion from its current tile if occupied
        if(minionList.contains(m) == false){
            return; // Minion not in the list
        }
        for(int i=0; i<map.getWidth(); i++){
            for(int j=0; j<map.getHeight(); j++){
                Tile currentTile = map.mapTiles[i][j];
                if(currentTile.getOccupant() == m){
                    currentTile.setOccupant(null);
                }
            }
        }
        // Place minion on the new tile
        t.setOccupant(m);
        m.setPositionX(t.getPosX());
        m.setPositionY(t.getPosY());
    }
    
    // create a random Minion on a random location
    public Minion spawnRandomizedMinionRandomLocation(String name){
        Random random = new Random();
        int x = random.nextInt(map.getWidth());
        int y = random.nextInt(map.getHeight());
        Tile t = map.mapTiles[x][y];
        if(t.isOccupied()) return null;
        Minion m = minionFactory.createRandomMinion(name);
        t.setOccupant(m);
        m.setPosition(x,y);
        minionList.add(m);
        return m ;
    }
    public Minion spawnAndPlaceMinion(int hp, int ap, int ar, int ms, int mapr, String name, int x, int y){
        if(x<0||y<0||x>=map.getWidth()||y>=map.getHeight()) return null;
        Tile t = map.mapTiles[x][y];
        if(t.isOccupied()) return null;
        Minion m = minionFactory.createMinion(hp, ap, ar, ms, mapr, name);
        t.setOccupant(m);
        m.setPosition(x,y);
        minionList.add(m);
        return m;
    }

    // place an existing minion at x,y (returns true on success)
    public boolean placeMinion(Minion m, int x, int y){
        if(!minionList.contains(m)) minionList.add(m);
        if(x<0||y<0||x>=map.getWidth()||y>=map.getHeight()) return false;
        Tile dst = map.mapTiles[x][y];
        if(dst.isOccupied()) return false;
        // remove from previous tile
        for(int i=0; i<map.getWidth(); i++){
            for(int j=0; j<map.getHeight(); j++){
                Tile currentTile = map.mapTiles[i][j];
                if(currentTile.getOccupant() == m){
                    currentTile.setOccupant(null);
                }
            }
        }
        dst.setOccupant(m);
        m.setPosition(x,y);
        return true;
    }
}
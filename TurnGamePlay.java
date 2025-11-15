public class TurnGamePlay {
    //every actions you can do in a turn ??
    private Minion selectedMinion;
    private int turnCouter;
    private MinionToMapController minionToMapController = new MinionToMapController();
    public TurnGamePlay(MinionToMapController minionToMapController){
        this.minionToMapController = minionToMapController;
    }
    public void start(){
        //A level ?
        this.turnCouter = 0;
        //starting the level 
        this.minionToMapController.spawnRandomizedMinionRandomLocation("random");

        //ask player for action
        
    }
    public int getTurnCounter(){
        return this.turnCouter;
    }
    public void nextTurn(){
        this.turnCouter++;
    }
}

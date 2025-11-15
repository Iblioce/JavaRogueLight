public class CoreGameplay {
    private MinionToMapController minionToMapController = new MinionToMapController();
    // Use the same MinionList instance from the controller
    private PlayerInput playerInput = new TerminalPlayerInput();
    private TurnGamePlay turnGamePlay;

    public CoreGameplay(){
    }
    public void startGame(){
        this.turnGamePlay = new TurnGamePlay(minionToMapController);
        this.turnGamePlay.start();
    }
    public MinionToMapController getMinionToMapController(){
        return this.minionToMapController;
    }
    public PlayerInput getPlayerInput(){
        return this.playerInput;
    }
    public TurnGamePlay getTurnGamePlay(){
        return this.turnGamePlay;
    }
    
}
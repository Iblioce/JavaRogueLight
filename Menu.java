public class Menu {
    private CoreGameplay coreGameplay;
    public void startNewGame(int mapWidth, int mapHeight){
        this.coreGameplay = new CoreGameplay();
        this.coreGameplay.getMinionToMapController().setUpNewGame(mapWidth, mapHeight);
    }
    public void loadGame(Map map, MinionList minionList,CoreGameplay coreGameplay){
        this.coreGameplay = coreGameplay;
        this.coreGameplay.getMinionToMapController().loadGame(map, minionList);
    }
    public CoreGameplay getCoreGamePlay(){
        return this.coreGameplay;
    }
}

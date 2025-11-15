
public class GameTest {
    public static void main(String[] args) {
        System.out.println("----------------");
        // same test but with CoreGameplay
        Menu menu = new Menu();
        menu.startNewGame(5,5);
        CoreGameplay game = menu.getCoreGamePlay(); 
        Minion test = game.getMinionToMapController().spawnAndPlaceMinion(1, 0, 0, 0, 0, "test", 2, 2);
        TerminalView view2 = new TerminalView(game.getMinionToMapController());
        System.out.println("Starting Game Test...");
        game.getMinionToMapController().moveMinionToTile(test, game.getMinionToMapController().getMap().mapTiles[3][3]);
        view2.displayMap();
        game.getPlayerInput().commandMoveMinion(test, game.getMinionToMapController().getMap().mapTiles[1][1], game.getMinionToMapController());
        view2.displayMap();
        
        
        // better lisibility ?
        System.out.println("New version --------\n");
        game.startGame();
        view2.displayMap();
    }


}

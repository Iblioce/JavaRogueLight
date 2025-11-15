
import java.util.Scanner;

public class TerminalPlayerInput implements PlayerInput {
    private Scanner scanner;
    private Minion selectedMinion;
    public TerminalPlayerInput(){
        this.scanner = new Scanner(System.in);
    }
    
    @Override
    public void commandMoveMinion(Minion m, Tile t, MinionToMapController controller){
        System.out.println("Enter the name of the minion to move:");
        String minionName = scanner.nextLine();
        Minion minionToMove = this.selectedMinion;
        if(minionToMove == null){
            System.out.println("Please select a minion!");
        }
        System.out.println("Where do you want to move (x y):");
        int x = scanner.nextInt();
        int y = scanner.nextInt();
        scanner.nextLine(); // consume the remaining newline
        /*need to be changed
        commandMoveMinion(minionToMove, game.getMinionToMapController().getMap().mapTiles[x][y], game.getMinionToMapController());
        
        */controller.moveMinionToTile(m, t);
    }
    public void setSelectedMinion(Minion m){
        this.selectedMinion = m;
    }

    
}

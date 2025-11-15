public class TerminalView {
    MinionToMapController minionToMapController;
    public TerminalView(MinionToMapController controller){
        this.minionToMapController = controller;
    }
    public void displayMap(){
        // Implementation to display the map in terminal
        int width = minionToMapController.getMap().getWidth();
        int height = minionToMapController.getMap().getHeight();
        for(int j=0; j<height; j++){
            for(int i=0; i<width; i++){
                Tile t =minionToMapController.getMap().mapTiles[i][j];
                if(t.isOccupied()){
                    System.out.print(t.getOccupant().getName().toUpperCase().charAt(0)+" "); // M for Minion
                } else {
                    System.out.print(". "); // . for empty tile
                }
            }
            System.out.println();
        }
        
    }
}

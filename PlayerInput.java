public interface PlayerInput {

    public default Minion selectMinion(MinionList minionList, String name){
        for(Minion m : minionList){
            if(m.getName().equals(name)){
                return m;
            }
        }
        return null;
    }
    public default  void commandMoveMinion(Minion m, Tile t, MinionToMapController controller){
        controller.moveMinionToTile(m, t);
    }
  
} 
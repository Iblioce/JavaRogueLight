import java.util.ArrayList;

public class MinionList extends ArrayList<Minion>{
        public MinionList(){
            super();
        }
        
        public boolean contains(Minion m){
            for(Minion minion : this){
                if(minion.equals(m)){
                    return true;
                }
            }
            return false;
        }
        public void removeFirstMinion(Minion m){
            for(int i=0; i<this.size(); i++){
                if(this.get(i).equals(m)){
                    super.remove(i);
                    return;
                }
            }
        }
}

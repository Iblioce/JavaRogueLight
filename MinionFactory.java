
import java.util.Random;

public class MinionFactory {
    public Minion createMinion(int healthPoint, int attackPoint, int attackRange, int moveSpeed, int maxActionPerRound, String name){
        Minion minion = new Minion(healthPoint, attackPoint, attackRange, moveSpeed, maxActionPerRound, name);
        return minion;
    }
    public Minion createRandomMinion(String name){
        Random random =new Random() ;
        Minion minion = new Minion(random.nextInt(2)+1,random.nextInt(2)+1 ,random.nextInt(2)+1 ,random.nextInt(2)+1 , 1, name);
        return minion;
    }
}

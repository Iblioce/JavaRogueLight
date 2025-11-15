public class Minion {
    private int healthPoint;
    private int attackPoint;
    private int attackRange;
    private int movementSpeed;
    private int remainingAction;
    private int maxActionPerRound;
    private String name;
    private int posX ;
    private int posY ;

    public Minion(int hp, int ap, int ar, int ms,int mapr,String n){
        this.healthPoint=hp;
        this.attackPoint=ap;
        this.attackRange=ar;
        this.movementSpeed=ms;
        this.maxActionPerRound = mapr;
        //Minions cannot attacks when they spawn(by default)
        this.remainingAction= 0;
        this.name = n;
        this.posX = -1;
        this.posY = -1;
    }

    public int getHealthPoint(){
        return this.healthPoint;
    }
    public int getAttackPoint(){
        return this.attackPoint;
    }
    public int getAttackRange(){
        return this.attackRange;
    }
    public int getmovementSpeed(){
        return this.movementSpeed;
    }
    public int getMaxActionPerRound(){
        return this.maxActionPerRound;
    }
    public int getRemainingAction(){
        return this.remainingAction;
    }
    public void setPositionX(int x){
        this.posX = x;
    }
    public void setPositionY(int y){
        this.posY = y;
    }
    public void setRemainingAction(int ra){
        this.remainingAction = ra;
    }
    public void setMaxActionPerRound(int mapr){
        this.maxActionPerRound=mapr;
    }
    public void setHealthPoint(int hp){
        this.healthPoint=hp;
    }
    public void setAttackPoint(int ap){
        this.attackPoint=ap;
    }
    public void setAttackRange(int ar){
        this.attackRange=ar;
    }
    public void setMovementSpeed(int ms){
        this.movementSpeed=ms;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public int getPosX(){ return this.posX; }
    public int getPosY(){ return this.posY; }
    public void setPosition(int x, int y){ this.posX = x; this.posY = y; }
}

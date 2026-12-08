public class spell extends upgrade{
    Double cooldown;
    Double damage;
    int maxTargets;
    public spell(int cost, String name, Double cooldown, Double damage, int maxTargets){
        super(cost, name);
        this.cooldown = cooldown;
        this.damage = damage;
        this.maxTargets = maxTargets;
    }
    public void use(Double cooldown, Double damage, int maxTargets){
        if(cooldown <= 0){
            /*check how many enemies there are and if there are more than maxTargets only deal damage/maxTargets to maxTarget amount of enemies. If there are less deal
            (damage/number of enemies) to all enemmies present.*/
            System.out.println("damage dealt");
        }
    }
}
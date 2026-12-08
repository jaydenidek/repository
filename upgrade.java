public class upgrade{
    int cost;
    String name;
    Boolean owned;
    public upgrade (int cost, String name, Boolean owned){
        this.cost = cost;
        this.name = name;
        this.owned = owned;
    }
    public void buy(int cost){
        if(coins >= cost){
            coins = coins - cost;
            this.owned = true;
        }
    }
}
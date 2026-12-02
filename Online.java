package kitchen.model;

public class Online extends Counter {

    public Online(String[] items, DaySales sales){
        super("Online", items, sales);
    }

    @Override 
    public int extraCharge(){
        return 40;
    }
}

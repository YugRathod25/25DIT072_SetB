package kitchen.model;

public class DineIn extends Counter {

    public DineIn(String[] items, DaySales sales){
        super("Dine-In", items, sales);

    }

    @Override
    public int extraCharge(){
        return 20;
    }

    
}

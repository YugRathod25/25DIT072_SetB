package kitchen.model;

public abstract class Counter implements Runnable{
    private String name;
    private String[] items;
    private DaySales sales;

    private int bill = 0;
    private int rejected = 0;
    private int amount = 0;

    Counter(String name, String[] items, DaySales sales){
        this.name = name;
        this.items = items;
        this.sales = sales;
    }

    public abstract int extraCharge();

    @Override
    public void run(){
        System.out.println("Thread started: " + name);
        for(String item: items){
            try{
                int price = Menu.price(item) + extraCharge();

                Thread.sleep(50);

                int billNo = sales.issueBill(price);

                bill++;
                amount += price;

                System.out.println(
                    String.format("B%02d", billNo) + " " + name + " " + item + " Rs." + price
                );
            }
            catch(ItemUnavailableException e){
                rejected++;
                System.out.println(name + " rejected: " + e.getMessage());
            }

            catch(InterruptedException e){
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    public String getName(){
        return name;
    }

    public int getBills(){
        return bill;
    }

    public int getRejected(){
        return rejected;
    }

    public int getAmount(){
        return amount;

    }
}

package kitchen.model;

public class DaySales {
    private int billCnt = 0;
    private int totalAmount = 0;

    public synchronized int issueBill(int amount){
        billCnt++;
        totalAmount += amount;
        return billCnt;
    }

    public synchronized int getBillCnt(){
        return billCnt;
    }

    public synchronized int getTotal(){
        return totalAmount;
    }
}

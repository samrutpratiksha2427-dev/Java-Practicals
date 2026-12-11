class StockMarket{
    private int availableShares=100;
    public synchronized void buyshares(String buyername,int quantity){
        System.out.println(buyername+" "+"wants to buy"+" "+quantity+" "+"shares");
        if(quantity<=availableShares){
            System.out.println(buyername+" "+"is purchase shares...");
            try{
                Thread.sleep(1000);
            }catch(InterruptedException e){
                System.out.println("thread interrupted");
            }
        
    
    availableShares=availableShares-quantity;
    System.out.println(buyername+" "+"successfully purchased"+" "+quantity+" "+"shares");
    System.out.println("remaining shares:"+" "+availableShares);
}
else
    {
    System.out.println("sorry"+" "+buyername+",only"+" "+availableShares+" "+"shares are available");

}
System.out.println();
    }
}
class buyer extends Thread{
    private StockMarket market;
    private String buyername;
    private int quantity;
    buyer(StockMarket market,String buyername,int quantity){
        this.market=market;
        this.buyername=buyername;
        this.quantity=quantity;
    }
    public void run(){
        market.buyshares(buyername, quantity);
    }

}
public class practical9 {
    public static void main(String[] args) {
        StockMarket market=new StockMarket();
        buyer b1=new buyer(market, "buyer 1", 60);
        buyer b2=new buyer(market, "buyer 2", 50);
        buyer b3=new buyer(market, "buyer 3", 40);
        b1.start();
        b2.start();
        b3.start();
    }
    
}

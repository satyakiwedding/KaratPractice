package Stock;

public class PriceRecord {

	 Stock stock;
	    int price;
	    String date;

	    public PriceRecord(Stock stock, int price, String date) {
	        this.stock = stock;
	        this.price = price;
	        this.date = date;
	    }
}

package Stock;

public class PriceRecord {
	
	/** Data for a single price record */
    Stock stock;
    int price;
    String date; // YYYY-MM-DD

    public PriceRecord(Stock stock, int price, String date) {
        this.stock = stock;
        this.price = price;
        this.date = date;
    }

}

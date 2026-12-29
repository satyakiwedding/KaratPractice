package Stock;

public class Transaction {
	
	/** Buy/Sell transaction */
    Stock stock;
    String transactionType; // "buy" or "sell"
    String date;
    int quantity;

    public Transaction(Stock stock, String transactionType, String date, int quantity) {
        this.stock = stock;
        this.transactionType = transactionType;
        this.date = date;
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Transaction: " + stock +
                ", Type: " + transactionType +
                ", Date: " + date +
                ", Quantity: " + quantity;
    }

}

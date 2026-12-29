package TransactionManagment;

public class Transaction {
	
	
	int transactionId;
    int accountId;
    TransactionType type;
    double amount;
    long timestampSec;

    public Transaction(int transactionId, int accountId,
                       TransactionType type, double amount, long timestampSec) {
        this.transactionId = transactionId;
        this.accountId = accountId;
        this.type = type;
        this.amount = amount;
        this.timestampSec = timestampSec;
    }

}

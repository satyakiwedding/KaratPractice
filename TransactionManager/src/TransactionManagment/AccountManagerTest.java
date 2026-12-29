package TransactionManagment;

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.*;

public class AccountManagerTest {
	
	 @Test
	    public void testBalance() {
	        AccountManager mgr = new AccountManager();
	        mgr.addAccount(new Account(1, "Alice"));

	        mgr.addTransaction(new Transaction(1, 1, TransactionType.CREDIT, 100, 1000));
	        mgr.addTransaction(new Transaction(2, 1, TransactionType.DEBIT, 30, 1010));

	        assertEquals(70.0, mgr.getBalance(1), 0.001);
	    }

	    @Test
	    public void testAverage() {
	        AccountManager mgr = new AccountManager();
	        mgr.addAccount(new Account(1, "Alice"));

	        mgr.addTransaction(new Transaction(1, 1, TransactionType.CREDIT, 100, 1000));
	        mgr.addTransaction(new Transaction(2, 1, TransactionType.DEBIT, 50, 1010));

	        Map<Integer, Double> avg = mgr.getAverageTransactionAmountByAccount();

	        assertEquals(75.0, avg.get(1), 0.001);
	    }

	    @Test
	    public void testFees() {
	        AccountManager mgr = new AccountManager();
	        mgr.addAccount(new Account(1, "Alice"));

	        mgr.addTransaction(new Transaction(1, 1, TransactionType.CREDIT, 100, 1000));
	        mgr.addTransaction(new Transaction(2, 1, TransactionType.DEBIT, 50, 1010));

	        Map<Integer, Integer> fees = mgr.getPaymentFeesByAccount();

	        assertEquals(3, (int) fees.get(1)); // 1 + 2
	    }

	    @Test
	    public void testSuspicious() {
	        AccountManager mgr = new AccountManager();
	        mgr.addAccount(new Account(1, "Alice"));

	        mgr.addTransaction(new Transaction(1, 1, TransactionType.DEBIT, 50, 1000));
	        mgr.addTransaction(new Transaction(2, 1, TransactionType.DEBIT, 60, 1030));
	        mgr.addTransaction(new Transaction(3, 1, TransactionType.DEBIT, 70, 1060));

	        List<Integer> res = mgr.getSuspiciousAccounts();

	        assertEquals(Arrays.asList(1), res);
	    }
	

}

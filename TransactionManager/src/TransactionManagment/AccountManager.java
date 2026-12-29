package TransactionManagment;

import java.util.*;
import java.util.stream.Collectors;

public class AccountManager {

	
	Map<Integer, Account> accounts = new HashMap<>();
    List<Transaction> transactions = new ArrayList<>();

    public void addAccount(Account account) {
        accounts.put(account.accountId, account);
    }

    public void addTransaction(Transaction tx) {
        transactions.add(tx);
    }

    //  Average transaction amount per account
    public Map<Integer, Double> getAverageTransactionAmountByAccount() {

//        Map<Integer, List<Transaction>> grouped = new HashMap<>();
//
//        for (Transaction t : transactions) {
//            grouped.computeIfAbsent(t.accountId, k -> new ArrayList<>()).add(t);
//        }
//
//        return grouped.entrySet().stream()
//                .collect(Collectors.toMap(
//                        e -> e.getKey(),
//                        e -> e.getValue().stream()
//                                .mapToDouble(t -> t.amount)
//                                .average()
//                                .orElse(0.0)
//                ))
    	Map<Integer, List<Transaction>> mapbyaccontid= new HashMap<Integer, List<Transaction>>();
    	for(Transaction t:transactions)
    	{
    		mapbyaccontid.computeIfAbsent(t.accountId, e-> new ArrayList<Transaction>()).add(t);
    	}
    	return mapbyaccontid.entrySet().stream().collect(Collectors.toMap(e->e.getKey(), e->e.getValue().stream().mapToDouble(x->x.amount).average().orElse(0.0)));
    	//return mapbyaccontid.entrySet().stream().collect(Collectors.toMap(e->e.getKey(), e->e.getValue().stream().mapToDouble(x->x.accountId).average().orElse(0.0)));
    	 }

    //  Balance calculation
    public double getBalance(int accountId) {
        double balance = 0;

        for (Transaction t : transactions) {
            if (t.accountId == accountId) {
                if (t.type == TransactionType.CREDIT) {
                    balance += t.amount;
                } else {
                    balance -= t.amount;
                }
            }
        }

        return balance;
    }

    // Simple fee logic
    public Map<Integer, Integer> getPaymentFeesByAccount() {
//        Map<Integer, Integer> result = new HashMap<>();
//
//        for (Transaction t : transactions) {
//            result.putIfAbsent(t.accountId, 0);
//
//            if (t.type == TransactionType.CREDIT) {
//                result.put(t.accountId, result.get(t.accountId) + 1);
//            } else {
//                result.put(t.accountId, result.get(t.accountId) + 2);
//            }
//        }
//
//        return result;
    	Map<Integer, Integer> result= new HashMap<Integer, Integer>();
    	for(Transaction t: transactions)
    	{
    		result.putIfAbsent(t.accountId, 0);
    		if(t.type==TransactionType.CREDIT)
    		{
    			result.put(t.accountId, result.get(t.accountId)+1);
    		}
    		else
    		{
    			result.put(t.accountId, result.get(t.accountId)+2);
    		}
    	}
    	return result;
    	
    }

    //  Advanced fee logic (after 3 free txns)
    public Map<Integer, Double> getTransactionFees() {

//        Map<Integer, List<Transaction>> grouped = new HashMap<>();
//
//        for (Transaction t : transactions) {
//            grouped.computeIfAbsent(t.accountId, k -> new ArrayList<>()).add(t);
//        }

//        Map<Integer, Double> fees = new HashMap<>();
//
//        for (Map.Entry<Integer, List<Transaction>> entry : grouped.entrySet()) {
//
//            List<Transaction> list = entry.getValue();
//
//            list.sort(Comparator.comparing(t -> t.timestampSec));
//
//            if (list.size() <= 3) {
//                fees.put(entry.getKey(), 0.0);
//                continue;
//            }
//
//            int creditCount = (int) list.subList(3, list.size())
//                    .stream().filter(t -> t.type == TransactionType.CREDIT).count();
//
//            int debitCount = (int) list.subList(3, list.size())
//                    .stream().filter(t -> t.type == TransactionType.DEBIT).count();
//
//            double total = creditCount * 1.0 + debitCount * 2.0;
//
//            fees.put(entry.getKey(), total);
//        }
//
//        return fees;
    	Map<Integer,Double> result= new HashMap<Integer, Double>();
    	Map<Integer,List<Transaction>> sortedmap= new HashMap<Integer, List<Transaction>>();
    	
    	for(Transaction transaction:transactions)
    	{
    		//sortedmap.putIfAbsent(transaction.accountId,k-> new ArrayList<>()).add(transaction);
    		sortedmap.computeIfAbsent(
    				transaction.accountId,
    			    k -> new ArrayList<>()
    			).add(transaction);
    	}
    	
    	for(Map.Entry<Integer, List<Transaction>> element: sortedmap.entrySet())
    	{
    		List<Transaction> sortedlist= new ArrayList<Transaction>();
    		double price=0.0;
    		sortedlist=element.getValue();
    		
    		sortedlist.sort(Comparator.comparing(t->t.timestampSec));
    		
    		if(sortedlist.size()<=3)
    		{
    			result.put(element.getKey(), 0.0);
    		}
    		for(int i=3;i<sortedlist.size();i++)
    		{
    			if(sortedlist.get(i).type== TransactionType.CREDIT)
    			{
    				price=price+1.0;
    			}
    			else if(sortedlist.get(i).type== TransactionType.DEBIT)
    			{
    				price+=2.0;
    			}
    			
    		}
    		result.put(element.getKey(), price);
    	}
        return result;
        
    }

    //  Suspicious accounts (3 debits >=50 within 60 sec)
    public List<Integer> getSuspiciousAccounts() {

        Map<Integer, List<Transaction>> grouped = new HashMap<>();

        for (Transaction t : transactions) {
            grouped.computeIfAbsent(t.accountId, k -> new ArrayList<>()).add(t);
        }

        List<Integer> result = new ArrayList<>();

        for (Map.Entry<Integer, List<Transaction>> entry : grouped.entrySet()) {

            List<Transaction> debits = entry.getValue().stream()
                    .filter(t -> t.type == TransactionType.DEBIT && t.amount >= 50)
                    .sorted(Comparator.comparing(t -> t.timestampSec))
                    .toList();

            int i = 0;

            for (int j = 0; j < debits.size(); j++) {

                while (debits.get(j).timestampSec - debits.get(i).timestampSec > 60) {
                    i++;
                }

                if (j - i + 1 >= 3) {
                    result.add(entry.getKey());
                    break;
                }
            }
        }

        Collections.sort(result);
        return result;
    }
}

package Stock;

import java.util.*;

public class Tradebook {
	
	 ArrayList<Transaction> transactions = new ArrayList<>();

	    public void addTransaction(Transaction transaction) {
	        transactions.add(transaction);
	    }

	    public int getTotal(ArrayList<StockCollection> stockCollections) {

//	        int total = 0;
//
//	        for (StockCollection sc : stockCollections) {
//
//	            List<PriceRecord> sorted = sc.priceRecords.stream()
//	                    .sorted(Comparator.comparing(p -> p.date))
//	                    .toList();
//
//	            int latestPrice = sorted.get(sorted.size() - 1).price;
//
//	            int quantity = 0;
//
//	            for (Transaction t : transactions) {
//	                if (!t.stock.equals(sc.stock)) continue;
//
//	                if ("buy".equalsIgnoreCase(t.transactionType)) {
//	                    quantity += t.quantity;
//	                } else if ("sell".equalsIgnoreCase(t.transactionType)) {
//	                    quantity -= t.quantity;
//	                }
//	            }
//
//	            total += quantity * latestPrice;
//	        }
//
//	        return total;

	    	int sum=0;
	    	List<PriceRecord> sortedstockprices= new ArrayList<PriceRecord>();
	    	
	    	for(StockCollection stock:stockCollections)
	    	{
	    		sortedstockprices=stock.priceRecords.stream().sorted(Comparator.comparing(x->x.date)).toList();
	    		int latestprice= sortedstockprices.get(sortedstockprices.size()-1).price;
	    		int qty=0;
	    		for(Transaction t: transactions)
	    		{
	    			
	    			if(t.stock.equals(stock.stock))
	    			{
	    				if(t.transactionType.equalsIgnoreCase("buy"))
	    				{
	    					qty=qty+t.quantity;
	    				}
	    				else if(t.transactionType.equalsIgnoreCase("sell"))
	    				{
	    					qty=qty-t.quantity;
	    				}
	    			}
	    		}
	    		 sum+=qty*latestprice;
	    	}
	    	return sum;
	    	
	    	
	    	
	    	
	        //	    	int total=0;
//	    	for(StockCollection stock: stockCollections)
//	    	{
//	    		ArrayList<PriceRecord> sortedPriceRecord= new ArrayList<PriceRecord>(stock.priceRecords);
//	    		
//	    		Collections.sort(sortedPriceRecord, new Comparator<PriceRecord>() {
//	    			public int compare(PriceRecord r1, PriceRecord r2)
//	    			{
//	    				return r1.date.compareTo(r2.date);
//	    			}
//				});
//	    		
//	    		int latestprice= sortedPriceRecord.get(sortedPriceRecord.size()-1).price;
//	    		int totalStocks=0;
//	    		for(Transaction transaction:transactions)
//	    		{
//	    			if(!transaction.stock.equals(stock.stock))
//	    			{
//	    				continue;
//	    			}
//	    			else if(transaction.transactionType.equals("buy"))
//	    			{
//	    				totalStocks=totalStocks+transaction.quantity;
//	    			}
//	    			else if(transaction.transactionType.equals("sell"))
//	    			{
//	    				totalStocks=totalStocks-transaction.quantity;
//	    			}
//	    		}
//	    		total+=totalStocks*latestprice;
//	    	}
//	    	return total;
	    }
	

}

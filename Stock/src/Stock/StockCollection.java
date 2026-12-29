package Stock;

import java.util.*;
import java.util.stream.*;

public class StockCollection {

	ArrayList<PriceRecord> priceRecords = new ArrayList<>();
    Stock stock;

    public StockCollection(Stock stock) {
        this.stock = stock;
    }

    public int getNumPriceRecords() {
        return priceRecords.size();
    }

    public void addPriceRecord(PriceRecord priceRecord) {
        if (!priceRecord.stock.equals(this.stock)) {
            throw new IllegalArgumentException("Stock mismatch");
        }
        priceRecords.add(priceRecord);
    }

    public int getMaxPrice() {
        return priceRecords.stream()
                .mapToInt(r -> r.price)
                .max()
                .orElse(-1);
    }

    public int getMinPrice() {
        return priceRecords.stream()
                .mapToInt(r -> r.price)
                .min()
                .orElse(-1);
    }

    public double getAvgPrice() {
        return priceRecords.stream()
                .mapToInt(r -> r.price)
                .average()
                .orElse(-1.0);
    }
// this function has to be edited
    public Object[] getBiggestChange() {

//        if (priceRecords == null || priceRecords.isEmpty()) return null;
//
//        List<PriceRecord> sorted = priceRecords.stream()
//                .sorted(Comparator.comparing(p -> p.date))
//                .toList();
//
//        int max = Integer.MIN_VALUE;
//        String fromDate = "";
//        String toDate = "";
//
//        for (int i = 0; i < sorted.size() - 1; i++) {
//            int prev = sorted.get(i).price;
//            int curr = sorted.get(i + 1).price;
//
//            int diff = curr - prev;
//
//            if (Math.abs(diff) > Math.abs(max)) {
//                max = diff;
//                fromDate = sorted.get(i).date;
//                toDate = sorted.get(i + 1).date;
//            }
//        }
//
//        return new Object[]{max, fromDate, toDate};
 
    	if(priceRecords==null || priceRecords.size()==0)
    	{
    		return null;
    	}
    	List<PriceRecord> sortedPriceRecord= new ArrayList<PriceRecord>();
    	sortedPriceRecord=priceRecords.stream().sorted(Comparator.comparing(t->t.date)).toList();
    	int max=0;
    	String startDate="";
    	String endDate="";
    	for(int i=0;i<sortedPriceRecord.size()-1;i++)
    	{
    		int prev=sortedPriceRecord.get(i).price;
    		int cur=sortedPriceRecord.get(i+1).price;
    		int diff= cur-prev;
    		if(Math.abs(diff)>Math.abs(max))
    		{
    			max=diff;
    			startDate=sortedPriceRecord.get(i).date;
    			endDate=sortedPriceRecord.get(i+1).date;
    		}
    		
    	}
    	return new Object[] {max,startDate,endDate};
    	
      }
	
}

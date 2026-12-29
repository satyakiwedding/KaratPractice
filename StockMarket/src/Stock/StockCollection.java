package Stock;

import java.util.*;

public class StockCollection {
	
	 List<PriceRecord> priceRecords = new ArrayList<>();
	    Stock stock;

	    public StockCollection(Stock stock) {
	        this.stock = stock;
	    }

	    public int getNumPriceRecords() {
	        return priceRecords.size();
	    }

	    public void addPriceRecord(PriceRecord pr) {
	        if (!pr.stock.equals(this.stock)) {
	            throw new IllegalArgumentException("Stock mismatch");
	        }
	        priceRecords.add(pr);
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

	    public Object[] getBiggestChange() {
	        if (priceRecords.size() < 2) return null;

	        priceRecords.sort(Comparator.comparing(r -> r.date));

	        int maxDiff = Integer.MIN_VALUE;
	        String fromDate = "";
	        String toDate = "";

	        for (int i = 0; i < priceRecords.size() - 1; i++) {
	            int diff = priceRecords.get(i + 1).price - priceRecords.get(i).price;

	            if (Math.abs(diff) > Math.abs(maxDiff)) {
	                maxDiff = diff;
	                fromDate = priceRecords.get(i).date;
	                toDate = priceRecords.get(i + 1).date;
	            }
	        }

	        return new Object[]{maxDiff, fromDate, toDate};
	    }

}

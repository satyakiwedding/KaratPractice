package Stock;

import org.junit.Test;
import static org.junit.Assert.*;

public class StockTest {
	
	@Test
    public void testPriceRecord() {
        Stock stock = new Stock("AAPL", "Apple Inc.");
        PriceRecord pr = new PriceRecord(stock, 100, "2023-07-01");

        assertEquals(stock, pr.stock);
        assertEquals(100, pr.price);
        assertEquals("2023-07-01", pr.date);
    }

    @Test
    public void testStockCollectionBasics() {
        Stock stock = new Stock("AAPL", "Apple Inc.");
        StockCollection sc = new StockCollection(stock);

        assertEquals(0, sc.getNumPriceRecords());
        assertEquals(-1, sc.getMaxPrice());
        assertEquals(-1, sc.getMinPrice());
        assertEquals(-1.0, sc.getAvgPrice(), 0.01);
    }

    @Test
    public void testWithData() {
        Stock stock = new Stock("AAPL", "Apple Inc.");
        StockCollection sc = new StockCollection(stock);

        sc.addPriceRecord(new PriceRecord(stock, 110, "2023-06-29"));
        sc.addPriceRecord(new PriceRecord(stock, 112, "2023-07-01"));
        sc.addPriceRecord(new PriceRecord(stock, 90, "2023-06-28"));
        sc.addPriceRecord(new PriceRecord(stock, 105, "2023-07-06"));

        assertEquals(4, sc.getNumPriceRecords());
        assertEquals(112, sc.getMaxPrice());
        assertEquals(90, sc.getMinPrice());
        assertEquals(104.25, sc.getAvgPrice(), 0.1);
    }

    @Test
    public void testBiggestChange() {
        Stock stock = new Stock("AAPL", "Apple Inc.");
        StockCollection sc = new StockCollection(stock);

        sc.addPriceRecord(new PriceRecord(stock, 110, "2023-06-29"));
        sc.addPriceRecord(new PriceRecord(stock, 112, "2023-07-01"));
        sc.addPriceRecord(new PriceRecord(stock, 90, "2023-06-28"));
        sc.addPriceRecord(new PriceRecord(stock, 105, "2023-07-06"));

        Object[] result = sc.getBiggestChange();

        assertEquals(20, result[0]);
        assertEquals("2023-06-28", result[1]);
        assertEquals("2023-06-29", result[2]);
    }


}

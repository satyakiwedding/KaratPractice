package Stock;

import java.util.Objects;

public class Stock {
	
	String symbol;
    String name;

    public Stock(String symbol, String name) {
        this.symbol = symbol;
        this.name = name;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Stock)) return false;
        Stock s = (Stock) other;
        return Objects.equals(symbol, s.symbol) &&
               Objects.equals(name, s.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(symbol, name);
    }
    

}

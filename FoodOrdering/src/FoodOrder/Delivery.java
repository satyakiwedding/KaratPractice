package FoodOrder;

public class Delivery {
	
	  int deliveryId;
	    int startMinute;
	    int endMinute;

	    public Delivery(int deliveryId, int startMinute, int endMinute) {
	        this.deliveryId = deliveryId;
	        this.startMinute = startMinute;
	        this.endMinute = endMinute;
	    }

	    public int getDurationMinutes() {
	        return endMinute - startMinute;
	    }

}

package FoodOrder;

import java.util.*;

public class OrderManager {

	List<Order> orders = new ArrayList<>();

    public void addOrder(Order order) {
        orders.add(order);
    }

    public void updateOrderStatus(int orderId, OrderStatus newStatus) {
        for (Order o : orders) {
            if (o.orderId == orderId) {
                o.status = newStatus;
                return;
            }
        }
    }

    // Task 2.1
    public void addDelivery(int orderId, Delivery delivery) {
//        for (Order o : orders) {
//            if (o.orderId == orderId) {
//                o.deliveries.add(delivery);
//                return;
//            }
//        }
  
    	for(Order order:orders)
    	{
    		if(order.orderId==orderId)
    		{
    			order.deliveries.add(delivery);
    			break;
    		}
    	}
        // ignore if not found
    }

    // Task 2.2
    public Map<Integer, Double> getAverageDeliveryTimeByRestaurant() {

//        Map<Integer, List<Integer>> durationsByRestaurant = new HashMap<>();
//
//        for (Order order : orders) {
//            for (Delivery d : order.deliveries) {
//
//                durationsByRestaurant
//                        .computeIfAbsent(order.restaurantId, k -> new ArrayList<>())
//                        .add(d.getDurationMinutes());
//            }
//        }
//
//        Map<Integer, Double> result = new HashMap<>();
//
//        for (Map.Entry<Integer, List<Integer>> entry : durationsByRestaurant.entrySet()) {
//
//            double avg = entry.getValue()
//                    .stream()
//                    .mapToInt(Integer::intValue)
//                    .average()
//                    .orElse(0.0);
//
//            result.put(entry.getKey(), avg);
//        }
//
//        return result;
    	Map<Integer, List<Integer>> deliverytimebyrestaurant= new HashMap<Integer, List<Integer>>();
    	for(Order order:orders)
    	{
    		for(Delivery d: order.deliveries)
    		{
    			deliverytimebyrestaurant.computeIfAbsent(order.restaurantId, k-> new ArrayList<Integer>()).add(d.getDurationMinutes());
    		}
    	}
    	Map<Integer, Double> result= new HashMap<Integer, Double>();
    	for(Map.Entry<Integer, List<Integer>> entry: deliverytimebyrestaurant.entrySet())
    	{
    		result.put(entry.getKey(), entry.getValue().stream().mapToInt(Integer::intValue).average().orElse(0.0));
    	}
    	return result;
    }

    public OrderStats getOrderStatistics() {

        int total = orders.size();
        int active = 0;
        int closed = 0;

        for (Order o : orders) {

            if (o.status == OrderStatus.PLACED ||
                o.status == OrderStatus.PREPARING ||
                o.status == OrderStatus.OUT_FOR_DELIVERY) {

                active++;

            } else if (o.status == OrderStatus.DELIVERED ||
                       o.status == OrderStatus.CANCELED) {

                closed++;
            }
        }

        return new OrderStats(total, active, closed);
    }
	
}

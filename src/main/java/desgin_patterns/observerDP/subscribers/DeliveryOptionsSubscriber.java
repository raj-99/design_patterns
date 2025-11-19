package desgin_patterns.observerDP.subscribers;

import desgin_patterns.observerDP.OrderPlaceInput;
import desgin_patterns.observerDP.OrderPlacedSubscriber;

public class DeliveryOptionsSubscriber implements OrderPlacedSubscriber {

    @Override
    public void onOrderPlaced(OrderPlaceInput orderPlacedInput) {
        // TODO Auto-generated method stub
        if(orderPlacedInput.orderType.equals("PRIME")){
            return;
        }

        System.out.println("Executing DeliveryOptionsSubscriber for normal order....");
    }

}

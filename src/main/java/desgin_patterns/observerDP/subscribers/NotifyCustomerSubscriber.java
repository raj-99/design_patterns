package desgin_patterns.observerDP.subscribers;

import desgin_patterns.observerDP.OrderPlacedSubscriber;

public class NotifyCustomerSubscriber implements OrderPlacedSubscriber {

    @Override
    public void onOrderPlaced(desgin_patterns.observerDP.OrderPlaceInput input) {
        System.out.println("Notifying customer for order type: " + input.orderType);
        executeNotification();
    }

    public void executeNotification() {
        System.out.println("Executing NotifyCustomerSubscriber...");
    }

}

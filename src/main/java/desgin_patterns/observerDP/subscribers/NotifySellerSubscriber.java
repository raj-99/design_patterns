package desgin_patterns.observerDP.subscribers;

import desgin_patterns.observerDP.OrderPlacedSubscriber;

public class NotifySellerSubscriber implements OrderPlacedSubscriber{

    @Override
    public void onOrderPlaced(desgin_patterns.observerDP.OrderPlaceInput input) {
        System.out.println("Notifying seller for order type: " + input.orderType);
        executeNotification();
    }

    public void executeNotification() {
        System.out.println("Executing NotifySellerSubscriber...");
    }

}

package desgin_patterns.observerDP;

import java.util.ArrayList;
import java.util.List;

/*
 * Acts as publisher in Observer DP
 */

public class Amazon {
    List<OrderPlacedSubscriber> subscribers;
    /*
     * 1. Maintain list of observers (subscribers)
     * 2. Methods to add, remove observers
     * 3. Notify observers when there is any update - Trigger an event
     */
    public Amazon() {
        this.subscribers = new ArrayList<>();
    }
    public void registerSubscriber(OrderPlacedSubscriber orderPlacedSubscriber) {
        this.subscribers.add(orderPlacedSubscriber);
    }

    public void unregisterSubscriber(OrderPlacedSubscriber orderPlacedSubscriber) {
        this.subscribers.remove(orderPlacedSubscriber);
    }

    public void triggerOrderPlaceSubscribers(OrderPlaceInput input) {
        for (OrderPlacedSubscriber subscriber : subscribers) {
            subscriber.onOrderPlaced(input);
        }
    }

}

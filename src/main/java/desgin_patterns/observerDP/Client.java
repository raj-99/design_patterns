package desgin_patterns.observerDP;

import desgin_patterns.observerDP.subscribers.DeliveryOptionsSubscriber;
import desgin_patterns.observerDP.subscribers.NotifyCustomerSubscriber;
import desgin_patterns.observerDP.subscribers.NotifySellerSubscriber;

public class Client {
    public static void main(String[] args) {
        // Bean Injection. -> In Production level, we can use Spring to do this.
        NotifySellerSubscriber orderPlacedSubscriber =  new NotifySellerSubscriber();
        DeliveryOptionsSubscriber deliveryOptionsSubscriber = new DeliveryOptionsSubscriber();
        NotifyCustomerSubscriber notifyCustomerSubscriber = new NotifyCustomerSubscriber();
        Amazon amazon = new Amazon();
        amazon.registerSubscriber(orderPlacedSubscriber);
        amazon.registerSubscriber(deliveryOptionsSubscriber);
        amazon.registerSubscriber(notifyCustomerSubscriber);

        amazon.triggerOrderPlaceSubscribers(new OrderPlaceInput("PRIME"));
        amazon.triggerOrderPlaceSubscribers(new OrderPlaceInput("NORMAL"));
    }

}

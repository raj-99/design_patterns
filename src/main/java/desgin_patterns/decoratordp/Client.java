package desgin_patterns.decoratordp;

public class Client {
    public static void main(String[] args) {
        IceCreamConeConstituents iceCreamConeConstituents1 = new OrangeCone();
        IceCreamConeConstituents iceCreamConeConstituents2 = new ChocoChips(iceCreamConeConstituents1);
        IceCreamConeConstituents iceCreamConeConstituents3 = new OrangeCone(iceCreamConeConstituents2);

        System.out.println("Final Desc : " + iceCreamConeConstituents3.getDesc());
        System.out.println("Final Cost : " + iceCreamConeConstituents3.getCost());


        IceCreamConeConstituents iceCream = new OrangeCone(
                                            new ChocoChips(
                                                new OrangeCone()
                                            )
                                        );

        System.out.println("iceCream Desc : " + iceCream.getDesc());
        System.out.println("iceCream Cost : " + iceCream.getCost());
    }

}

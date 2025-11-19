package desgin_patterns.decoratordp;

public class OrangeCone implements IceCreamConeConstituents {
    private IceCreamConeConstituents iceCreamConeConstituents;

    public OrangeCone(IceCreamConeConstituents iceCreamConeConstituents) {
        this.iceCreamConeConstituents = iceCreamConeConstituents;
    }

    public OrangeCone() {
    }

    @Override
    public int getCost() {
        if(iceCreamConeConstituents == null) {
                return 20;
            }
        return 20 + iceCreamConeConstituents.getCost();
    }

    @Override
    public String getDesc() {
        if (iceCreamConeConstituents == null) {
            return "Orange Cone";
        }
        return iceCreamConeConstituents.getDesc() + ", Orange Cone";
    }

}

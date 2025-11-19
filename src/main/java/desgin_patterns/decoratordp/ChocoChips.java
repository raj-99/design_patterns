package desgin_patterns.decoratordp;

public class ChocoChips implements IceCreamConeConstituents {
    private IceCreamConeConstituents iceCreamConeConstituents;

    public ChocoChips(IceCreamConeConstituents iceCreamConeConstituents) {
        this.iceCreamConeConstituents = iceCreamConeConstituents;
    }

    @Override
    public int getCost() {
        return 5 + iceCreamConeConstituents.getCost();
    }

    @Override
    public String getDesc() {
        return iceCreamConeConstituents.getDesc() + ", ChocoChips";
    }

}

package desgin_patterns.factorydp.component;

import desgin_patterns.factorydp.Button;

public class IosButton implements Button {

    @Override
    public void changeSize() {
        System.out.println("Ios Button size changed");
    }

    @Override
    public void changeColor() {
        System.out.println("Ios Button color changed");
    }

}

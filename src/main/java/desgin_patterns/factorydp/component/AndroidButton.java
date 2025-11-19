package desgin_patterns.factorydp.component;

import desgin_patterns.factorydp.Button;

public class AndroidButton implements Button {

    @Override
    public void changeSize() {
        System.out.println("Android Button size changed");
    }

    @Override
    public void changeColor() {
        System.out.println("Android Button color changed");
    }

}

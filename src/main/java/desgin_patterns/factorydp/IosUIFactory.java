package desgin_patterns.factorydp;

import desgin_patterns.factorydp.component.IosButton;
import desgin_patterns.factorydp.component.IosMenu;

public class IosUIFactory implements UIFactory {

    @Override
    public Button createButton() {
        return new IosButton();
    }

    @Override
    public Menu createMenu() {
        return new IosMenu();
    }

}

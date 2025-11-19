package desgin_patterns.factorydp;

import desgin_patterns.factorydp.component.AndroidButton;
import desgin_patterns.factorydp.component.AndroidMenu;

public class AndroidUIFactory implements UIFactory {

    @Override
    public Button createButton() {
        return new AndroidButton();
    }

    @Override
    public Menu createMenu() {
        return new AndroidMenu();
    }

}

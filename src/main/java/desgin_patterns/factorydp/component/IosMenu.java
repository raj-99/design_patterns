package desgin_patterns.factorydp.component;

import desgin_patterns.factorydp.Menu;

public class IosMenu implements Menu {

    @Override
    public void createMenu() {
        System.out.println("Creating iOS Menu");
    }

    @Override
    public void addListItemToMenu() {
        System.out.println("Adding list item to iOS Menu");
    }

}

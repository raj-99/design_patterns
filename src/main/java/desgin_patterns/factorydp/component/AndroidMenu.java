package desgin_patterns.factorydp.component;

import desgin_patterns.factorydp.Menu;

public class AndroidMenu implements Menu {

    @Override
    public void createMenu() {
        System.out.println("Creating Android Menu");
    }

    @Override
    public void addListItemToMenu() {
        System.out.println("Adding list item to Android Menu");
    }

}

package desgin_patterns.factorydp;

public class Flutter {

    public void setTheme() {
        System.out.println("Flutter Theme is set");
    }

    public void setRefreshRate() {
        System.out.println("Flutter Refresh Rate is set");
    }

    public UIFactory getFactory(String platform) throws Exception{
        return UIFactoryFactory.getUIFactory(platform);
    }

}

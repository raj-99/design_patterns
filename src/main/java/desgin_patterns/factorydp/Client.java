package desgin_patterns.factorydp;

public class Client {
    public static void main(String[] args) throws Exception {
        Flutter flutter = new Flutter();
        UIFactory iosFactory =  flutter.getFactory("Android");
        Button b =  iosFactory.createButton();
        b.changeColor();
        b.changeSize();

        iosFactory.createMenu();
    }
}

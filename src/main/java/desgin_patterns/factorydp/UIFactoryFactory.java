package desgin_patterns.factorydp;

public class UIFactoryFactory {
    /**
     * practical factory implementation... 
     * used 99% of times.
     * @param platform
     * @return
     * @throws Exception
     */
    public static UIFactory getUIFactory(String platform) throws Exception{
        switch (platform) {
            case "ios" -> {
                return new IosUIFactory();
            }
            case "Android" -> {
                return new AndroidUIFactory();
            }
            default -> throw new Exception("Not Supported...");
        }
    }

}

package market;
import prices.InvalidPriceException;
import prices.Price;


public class CurrentMarketTracker {

    private static CurrentMarketTracker instance;

    public static CurrentMarketTracker getInstance(){
        if(instance == null){
            instance = new CurrentMarketTracker();
        }
        return instance;
    }

    public void updateMarket(String symbol, Price buyPrice, int buyVolume, Price sellPrice, int sellVolume) throws InvalidPriceException {

        Price marketWidth = (buyPrice != null && sellPrice != null) ? sellPrice.subtract(buyPrice) : new Price(0);

        CurrentMarketSide buySide = new CurrentMarketSide(buyPrice, buyVolume);
        CurrentMarketSide sellSide = new CurrentMarketSide(sellPrice, sellVolume);

        System.out.println("*********** Current Market ***********");
        System.out.printf("*%s \t%s - %s [%s]\n", symbol,buySide,sellSide,marketWidth);
        System.out.println("**************************************");

        CurrentMarketPublisher.getInstance().acceptCurrentMarket(symbol, buySide, sellSide);

    }
}

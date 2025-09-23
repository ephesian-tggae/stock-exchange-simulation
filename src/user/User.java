package user;
import tradables.TradableDTO;
import java.util.HashMap;
import market.*;


public class User implements CurrentMarketObserver {

    private String userId;
    private HashMap<String, TradableDTO> tradables;
    private HashMap<String, CurrentMarketSide[]> currentMarkets;

    public User(String userId) throws DataValidationException {
        setUserId(userId);
        this.tradables = new HashMap<>();
        this.currentMarkets = new HashMap<>();
    }

    private void setUserId(String userId) throws DataValidationException{
        if(userId.length() != 3){
            throw new DataValidationException("User most be only letters");
        }

        for(int i = 0; i < userId.length(); i++){
            char currChar = userId.charAt(i);

            if(!Character.isLetter(currChar)){
                throw new DataValidationException("User most be only letters");
            }
        }

        this.userId = userId;
    }

    public void updateTradable(TradableDTO o){
        if (o == null) {
            return;
        }

        tradables.put(o.tradableId(), o);
    }

    public void updateCurrentMarket(String symbol, CurrentMarketSide buySide, CurrentMarketSide sellSide){

        CurrentMarketSide[] currentMarketSidesArray = new CurrentMarketSide[2];

        currentMarketSidesArray[0] = buySide;
        currentMarketSidesArray[1] = sellSide;

        currentMarkets.put(symbol, currentMarketSidesArray);
    }

    public String getCurrentMarkets(){

        StringBuilder currentMartketString = new StringBuilder();

        for(String symbol : currentMarkets.keySet()){

            CurrentMarketSide[] marketSides = currentMarkets.get(symbol);

            currentMartketString.append(String.format("%s %s - %s%n", symbol,  marketSides[0], marketSides[1]));
        }
        return currentMartketString.toString();
    }

    @Override
    public String toString() {
        StringBuilder userString = new StringBuilder();
        userString.append("User Id: ").append(userId).append("\n");

        for(TradableDTO t : tradables.values()){
            userString.append(" Product: ").append(t.product())
                    .append(", Price: ").append(t.price())
                    .append(", OriginalVolume: ").append(t.originalVolume())
                    .append(", RemainingVolume: ").append(t.remainingVolume())
                    .append(", CancelledVolume: ").append(t.cancelledVolume())
                    .append(", FilledVolume: ").append(t.filledVolume())
                    .append(", User: ").append(t.user())
                    .append(", Side: ").append(t.side())
                    .append(", Id: ").append(t.tradableId())
                    .append("\n");
        }

        return userString.toString();
    }

    public String getUserId() {
        return this.userId;
    }
}

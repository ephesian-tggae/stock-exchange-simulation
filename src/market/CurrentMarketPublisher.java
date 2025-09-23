package market;
import java.util.ArrayList;
import java.util.HashMap;

public class CurrentMarketPublisher {

    private static CurrentMarketPublisher instance;

    private HashMap<String, ArrayList<CurrentMarketObserver>> filters;

    public static CurrentMarketPublisher getInstance(){
        if(instance == null){
            instance = new CurrentMarketPublisher();
        }
        return instance;
    }

    private CurrentMarketPublisher(){
        filters = new HashMap<>();
    }

    public void subscribeCurrentMarket(String symbol, CurrentMarketObserver cmo){

        if(filters.containsKey(symbol)){
            filters.get(symbol).add(cmo);
        } else {
            ArrayList<CurrentMarketObserver> newCurrentMarkerObserver = new ArrayList<>();
            filters.put(symbol, newCurrentMarkerObserver);
            newCurrentMarkerObserver.add(cmo);
        }
    }

    public void unSubscribeCurrentMarket(String symbol, CurrentMarketObserver cmo){

        if(filters.containsKey(symbol)){
            filters.get(symbol).remove(cmo);
        } else return;
    }

    public void acceptCurrentMarket(String symbol, CurrentMarketSide buySide, CurrentMarketSide sellSide){

        if(!filters.containsKey(symbol)){
            return;
        }

        for(CurrentMarketObserver index : filters.get(symbol)){
            index.updateCurrentMarket(symbol, buySide, sellSide);
        }
    }
}

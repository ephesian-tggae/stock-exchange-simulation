package tradables;
import prices.Price;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;
import java.util.Collections;

import user.DataValidationException;
import user.UserManager;

public class ProductBookSide {

    BookSide side;
    final TreeMap<Price, ArrayList<Tradable>> bookEntries;

    public ProductBookSide(BookSide side) throws DataValidationException {

        if (side == null) {
            throw new DataValidationException("Side can't be null");
        }

        this.side = side;
        if(side == BookSide.BUY){
            this.bookEntries = new TreeMap<>(Collections.reverseOrder());
        }   else {
            this.bookEntries = new TreeMap<>();
        }
    }

    public TradableDTO add(Tradable o) throws DataValidationException {
        Price price = o.getPrice();
        if(bookEntries.containsKey(price)){
            bookEntries.get(price).add(o);
        } else {
            ArrayList<Tradable> newList = new ArrayList<>();
            newList.add(o);
            bookEntries.put(price, newList);
        }

        UserManager.getInstance().updateTradable(o.getUser(), new TradableDTO(o));

        return new TradableDTO(o);
    }

    public Price topOfBookPrice(){

        if(bookEntries.isEmpty()){
            return null;
        }

        return bookEntries.firstKey();
    }

    public int topOfBookVolume(){

        if (bookEntries.isEmpty()) {
            return 0;
        }

        Price topPrice = bookEntries.firstKey();
        ArrayList<Tradable> tradablesAtTopPrice = bookEntries.get(topPrice);

        int totalVolume = 0;
        for (Tradable t : tradablesAtTopPrice){
            totalVolume += t.getRemainingVolume();
        }

        return totalVolume;
    }

    public void tradeOut(Price price, int vol) throws DataValidationException {

        if(topOfBookPrice() == null || topOfBookPrice().compareTo(price) > 0){
            return;
        }

        Price atPrice = topOfBookPrice();
        ArrayList<Tradable> tradableAtPrice = bookEntries.get(atPrice);

        int totalVolAtPrice = 0;
        for (Tradable t : tradableAtPrice){
            totalVolAtPrice += t.getRemainingVolume();
        }

        while(vol >= totalVolAtPrice) {
            for(Tradable t : tradableAtPrice){

                int rv = t.getRemainingVolume();

                t.setFilledVolume(t.getOriginalVolume());

                t.setRemainingVolume(0);

                System.out.println("FULL FILL: " + t);

                UserManager.getInstance().updateTradable(t.getUser(), new TradableDTO(t));
            }

            bookEntries.remove(atPrice);
            return;
        }


        int remainder = vol;
        for(Tradable t : tradableAtPrice){
            double ratio = t.getRemainingVolume() / (double) totalVolAtPrice;

            int toTrade = (int) (vol * ratio);

            toTrade = Math.min(toTrade, remainder);

            t.setFilledVolume(t.getFilledVolume() + toTrade);

            t.setRemainingVolume(t.getRemainingVolume() - toTrade);

            System.out.println("PARTIAL FILL: " + t);

            UserManager.getInstance().updateTradable(t.getUser(), new TradableDTO(t));

            remainder -= toTrade;
            if(remainder <= 0){
                return;
            }
        }
    }

    public TradableDTO cancel(String tradableId) throws DataValidationException {
        for(Map.Entry<Price, ArrayList<Tradable>> entry : bookEntries.entrySet()){
            ArrayList<Tradable> tradableList = entry.getValue();
            for(Tradable t : tradableList){
                if(t.getId().equals(tradableId)){

                    //System.out.println("**CANCEL: " + t);

                    tradableList.remove(t);

                    t.setCancelledVolume(t.getCancelledVolume() + t.getRemainingVolume());

                    t.setRemainingVolume(0);

                    if(tradableList.isEmpty()){
                        bookEntries.remove(entry.getKey());
                    }

                    UserManager.getInstance().updateTradable(t.getUser(), new TradableDTO(t));

                    return new TradableDTO(t);
                }
            }
        }
        return null;
    }



    public TradableDTO removeQuotesForUser(String userName) throws DataValidationException {
        for(Map.Entry<Price, ArrayList<Tradable>> entry : bookEntries.entrySet()){
            ArrayList<Tradable> tradableList = entry.getValue();
            for(Tradable t : tradableList){
                if(t.getUser().equals(userName)){
                    TradableDTO cancelledDTO = cancel(t.getId());

                    tradableList.remove(t);

                    if (tradableList.isEmpty()) {
                        bookEntries.remove(entry.getKey());
                    }

                    UserManager.getInstance().updateTradable(t.getUser(), new TradableDTO(t));

                    return cancelledDTO;
                }
            }
        }
        return null;
    }

    @Override
    public String toString() {
        if(bookEntries.isEmpty()){
            return "\t<Empty>";
        }

        StringBuilder result = new StringBuilder();
        for(Map.Entry<Price, ArrayList<Tradable>> entry : bookEntries.entrySet()){
            result.append("\t").append(entry.getKey()).append(": \n");
            for(Tradable tradable : entry.getValue()){
                result.append("\t\t").append(tradable).append("\n");
            }
        }
        return result.toString();
    }
}

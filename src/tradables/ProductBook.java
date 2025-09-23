package tradables;
import prices.InvalidPriceException;
import prices.Price;
import user.DataValidationException;
import market.*;

public class ProductBook {

    String product;
    ProductBookSide buySide;
    ProductBookSide sellSide;

    public ProductBook(String product) throws DataValidationException {

        if(product.isEmpty() || product.length() > 5){
            throw new DataValidationException("product has to be 1 to 5 characters long");
        }

        if(product == null){
            throw new DataValidationException("Failed to make product book: null");
        }


        this.product = product;
        this.buySide = new ProductBookSide(BookSide.BUY);
        this.sellSide = new ProductBookSide(BookSide.SELL);
    }

    public void tryTrade() throws DataValidationException {

        Price topBuyPrice = buySide.topOfBookPrice();

        Price topSellPrice = sellSide.topOfBookPrice();

        if(topBuyPrice == null || topSellPrice == null){
            return;
        }

        int totalToTrade = Math.max(buySide.topOfBookVolume(), sellSide.topOfBookVolume());

        if(totalToTrade < 0){
            return;
        }

        while(totalToTrade > 0){
            if(buySide.topOfBookPrice() == null || sellSide.topOfBookPrice() == null){
                return;
            } else if (sellSide.topOfBookPrice().compareTo(buySide.topOfBookPrice()) > 0) {
                return;
            }

            int toTrade = Math.min(buySide.topOfBookVolume(), sellSide.topOfBookVolume());

            buySide.tradeOut(topBuyPrice, toTrade);
            sellSide.tradeOut(topBuyPrice, toTrade);

            totalToTrade -= toTrade;
        }
    }

    public TradableDTO add(Tradable t) throws DataValidationException, InvalidPriceException {
        //System.out.println("**ADD: " + t);

        if(t == null){
            throw new DataValidationException("Tradable can't be null");
        }

        TradableDTO dto;
        if(t.getSide() == BookSide.BUY){
            dto = buySide.add(t);
        } else {
            dto = sellSide.add(t);
        }

        tryTrade();
        updateMarket();
        return dto;
    }

    public TradableDTO[] add(Quote qte) throws DataValidationException {

        if(qte == null){
            throw new DataValidationException("Quote can't be null");
        }

        buySide.removeQuotesForUser(qte.getUser());
        sellSide.removeQuotesForUser(qte.getUser());

        TradableDTO buyDTO = buySide.add(qte.getQuoteSide(BookSide.BUY));
        TradableDTO sellDTO = sellSide.add(qte.getQuoteSide(BookSide.SELL));

        tryTrade();

        TradableDTO[] result = new TradableDTO[2];
        result[0] = buyDTO;
        result[1] = sellDTO;
        return result;
    }

    public TradableDTO cancel(BookSide side, String orderId) throws DataValidationException, InvalidPriceException {
        TradableDTO result;

        if(side == BookSide.BUY){
            result = buySide.cancel(orderId);
        }else {
            result = sellSide.cancel(orderId);
        }

        updateMarket();
        return result;
    }

    public TradableDTO[] removeQuotesForUser(String userName) throws DataValidationException, InvalidPriceException {

        TradableDTO buyDTO = buySide.removeQuotesForUser(userName);
        TradableDTO sellDTO = sellSide.removeQuotesForUser(userName);

        TradableDTO[] result = new TradableDTO[2];
        result[0] = buyDTO;
        result[1] = sellDTO;
        updateMarket();
        return result;
    }

    public String getTopOfBookString(BookSide side){

        Price topPrice = null;
        int topVol = 0;

        if (side == BookSide.BUY) {
            topPrice = buySide.topOfBookPrice();
            topVol = buySide.topOfBookVolume();
        }else if(side == BookSide.SELL){
            topPrice = sellSide.topOfBookPrice();
            topVol = sellSide.topOfBookVolume();
        }

        if(topPrice == null) {
            return "Top of " + side + " book: $0.00" + " x " + topVol;
        }

        return "Top of " + side + " book: " + topPrice + " x " + topVol;
    }

    private void updateMarket() throws InvalidPriceException {

        Price buyPrice = buySide.topOfBookPrice();
        int buyVolume = buySide.topOfBookVolume();
        Price sellPrice = sellSide.topOfBookPrice();
        int sellVolume = sellSide.topOfBookVolume();

        CurrentMarketTracker.getInstance().updateMarket(product,buyPrice,buyVolume,sellPrice,sellVolume);
    }

    @Override
    public String toString() {
        return "Product: " + product + "\n" +
                "Side: " + BookSide.BUY + "\n" +
                buySide.toString() + "\n" +
                "Side: " + BookSide.SELL + "\n" +
                sellSide.toString();
    }
}

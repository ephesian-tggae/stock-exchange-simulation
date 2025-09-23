package tradables;
import prices.Price;
import user.DataValidationException;

public class Quote {
    private String user;
    private String product;
    private QuoteSide buySide;
    private QuoteSide sellSide;

    public Quote(String symbol, Price buyPrice,  int buyVolume, Price sellPrice, int sellVolume,
                 String userName) throws DataValidationException {


        this.user = userName;
        this.product = symbol;
        this.buySide = new QuoteSide(userName, symbol, BookSide.BUY, buyPrice, buyVolume);
        this.sellSide = new QuoteSide( userName, symbol, BookSide.SELL, sellPrice, sellVolume);
    }

    public QuoteSide getQuoteSide(BookSide sideIn) throws DataValidationException {
        if (sideIn == BookSide.BUY) {
            return buySide;
        } else if (sideIn == BookSide.SELL) {
            return sellSide;
        } else {
            throw new DataValidationException("Invalid BookSide value");
        }
    }

    public String getSymbol(){
        return product;
    }

    public String getUser(){
        return user;
    }
}


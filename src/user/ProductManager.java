package user;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;

import prices.InvalidPriceException;
import tradables.*;



public class ProductManager {

    private static ProductManager instance;
    private HashMap<String, ProductBook> productBooks;

    private ProductManager(){
        productBooks = new HashMap<>();
    }

    public static ProductManager getInstance(){

        if(instance == null){
            instance = new ProductManager();
        }

        return instance;
    }

    public void addProduct(String symbol) throws DataValidationException{

        if(symbol == null){
            throw new DataValidationException("symbol can't be null");
        }

        if (!productBooks.containsKey(symbol)) {
            productBooks.put(symbol, new ProductBook(symbol));
        }
    }

    public ProductBook getProductBook(String symbol) throws DataValidationException {

        if (!productBooks.containsKey(symbol)){
            throw new DataValidationException("Product doesn't exist");
        }

        return productBooks.get(symbol);
    }

    public String getRandomProduct() throws DataValidationException{

        if(!productBooks.isEmpty()){
            throw new DataValidationException("The product doesn't exist");
        }

        List<String> productSymbols = new ArrayList<>(productBooks.keySet());

        Random random = new Random();
        int randomSymbol = random.nextInt(productSymbols.size());

        return productSymbols.get(randomSymbol);
    }

    public TradableDTO addTradable(Tradable o) throws DataValidationException, InvalidPriceException {

        if(o == null){
            throw new DataValidationException("Tradable can't be null");
        }

        String productSymbol = o.getProduct();
        ProductBook productBook = getProductBook(productSymbol);

        TradableDTO tradableDTO = productBook.add(o);
        String userId = o.getUser();

        UserManager.getInstance().updateTradable(userId, tradableDTO);
        return tradableDTO;
    }

    public TradableDTO[] addQuote(Quote q) throws DataValidationException, InvalidPriceException {

        if(q == null){
            throw new DataValidationException("Quote can't be null");
        }

        String productSymbol = q.getSymbol();
        ProductBook productBook = getProductBook(productSymbol);

        String userId = q.getUser();
        productBook.removeQuotesForUser(userId);

        QuoteSide buySide = q.getQuoteSide(BookSide.BUY);
        TradableDTO buyTradableDTO = addTradable(buySide);

        QuoteSide sellSide = q.getQuoteSide(BookSide.SELL);
        TradableDTO sellTradableDTO = addTradable(sellSide);

        return new TradableDTO[]{buyTradableDTO, sellTradableDTO};
    }

    public TradableDTO cancel(TradableDTO o) throws DataValidationException, InvalidPriceException {

        if(o == null){
            throw new DataValidationException("TradableDTO can't be null");
        }

        String productSymbol = o.product();

        ProductBook book = productBooks.get(productSymbol);

        TradableDTO cancelled = book.cancel(o.side(), o.tradableId());

        if (cancelled == null){
            System.out.println("Cancellation has failed");
            return null;
        }

        return cancelled;
    }

    public TradableDTO[] cancelQuote(String symbol, String user) throws DataValidationException, InvalidPriceException {

        if(!productBooks.containsKey(symbol)){
            throw new DataValidationException("product doesn't exist");
        }

        ProductBook book = productBooks.get(symbol);

        return book.removeQuotesForUser(user);
    }

    @Override
    public String toString() {

        StringBuilder bookStore = new StringBuilder();

        for(ProductBook book : productBooks.values()){
            bookStore.append(book.toString()).append("\n\n");
        }

        return bookStore.toString();
    }
}



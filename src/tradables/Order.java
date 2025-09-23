package tradables;
import prices.Price;
import user.DataValidationException;

public class Order implements Tradable{
    private final String user;
    private final String product;
    private final Price price;
    private final BookSide side;
    private final int originalVolume;
    private int remainingVolume;
    private int cancelledVolume;
    private int filledVolume;
    private final String id;

    public Order(String user, String product, Price price, BookSide side, int originalVolume) throws DataValidationException {

        //makes sure user is only made up of letters
        for(int i = 0; i < user.length(); i++){
            char currChar = user.charAt(i);

            if(!Character.isLetter(currChar)){
                throw new DataValidationException("User most be only letters");
            }
        }

        //makes sure product is between 1 and 5
        if(product.isEmpty() || product.length() > 5){
            throw new DataValidationException("product has to be 1 to 5 characters long");
        }

        //makes sure only letter/number and "." are in the product
        for(int i = 0; i < product.length(); i++){
            char curr = product.charAt(i);
            if(!Character.isLetterOrDigit(curr) && curr != '.'){
                throw new DataValidationException("Can only be letter number or '.'");
            }
        }

        //checking if price is null
        if(price == null){
            throw new DataValidationException("Price cannot be null");
        }

        if(side == null){
            throw new DataValidationException("Side cannot be null");
        }

        //making sure originalVolume is between 0 and 10,000
        if(originalVolume <= 0 || originalVolume >= 10000){
            throw new DataValidationException("Original volume must be greater than 0 and " +
                    "less than 10,000");
        }

        this.user = user;
        this.product = product;
        this.price = price;
        this.side = side;
        this.originalVolume = originalVolume;
        remainingVolume = originalVolume;
        filledVolume = 0;
        cancelledVolume = 0;
        this.id = user +  product + price.toString() + System.nanoTime();
    }

    public String getUser(){
        return user;
    }

    public String getProduct(){
        return product;
    }

    public Price getPrice(){
        return price;
    }

    public BookSide getSide(){
        return side;
    }

    public int getOriginalVolume(){
        return originalVolume;
    }

    public int getRemainingVolume(){
        return remainingVolume;
    }

    public void setRemainingVolume(int newVol) throws DataValidationException {
        if(newVol < 0){
            throw new DataValidationException("Remaining volume can't be negative");
        } else if (newVol > originalVolume) {
            throw new DataValidationException("Remaining volume can't be greater than original volume");
        }
        this.remainingVolume = newVol;
    }

    public int getFilledVolume(){
        return filledVolume;
    }

    public void setFilledVolume(int newVol) throws DataValidationException {
        if(newVol < 0){
            throw new DataValidationException("Filled volume can't be negative");
        } else if (newVol > originalVolume) {
            throw new DataValidationException("Filled volume can't be more than original volume");
        }
        this.filledVolume = newVol;
    }

    public int getCancelledVolume(){
        return cancelledVolume;
    }

    public void setCancelledVolume(int newVol) throws DataValidationException {
        if(newVol < 0){
            throw new DataValidationException("Cancelled volume can't be negative");
        } else if (newVol + filledVolume > originalVolume) {
            throw new DataValidationException("Cancelled volume can't be more than original volume");
        }
        this.cancelledVolume = newVol;
    }

    public String getId(){
        return id;
    }

    @Override
    public String toString(){
        return String.format("%s %s Order: %s at %s, Orig Vol: %d, Rem Vol: %d, Fill Vol: %d" +
                        ", CXL Vol: %d, Id: %s", user, side, product, price, originalVolume, remainingVolume,
                filledVolume, cancelledVolume, id);
    }

    public TradableDTO makeTradableDTO()  {
        return new TradableDTO(this);
    }
}
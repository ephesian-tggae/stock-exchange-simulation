package tradables;
import prices.Price;
import user.DataValidationException;

public interface Tradable {
    String getId();
    int getRemainingVolume();
    void setCancelledVolume(int newVol) throws DataValidationException;
    int getCancelledVolume();
    void setRemainingVolume(int newVol) throws DataValidationException;
    TradableDTO makeTradableDTO();
    Price getPrice();
    void setFilledVolume(int newVol) throws DataValidationException;
    int getFilledVolume();
    BookSide getSide();
    String getUser();
    String getProduct();
    int getOriginalVolume();
}

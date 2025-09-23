package tradables;
import prices.Price;

public record TradableDTO(String user, String product, Price price, BookSide side, int originalVolume,
                          int cancelledVolume, int filledVolume, int remainingVolume, String tradableId) {

    public TradableDTO(Tradable tradable){
        this(tradable.getUser(), tradable.getProduct(), tradable.getPrice(),tradable.getSide(),
                tradable.getOriginalVolume(),tradable.getCancelledVolume(),tradable.getFilledVolume(),
                tradable.getRemainingVolume(),tradable.getId());
    }
}

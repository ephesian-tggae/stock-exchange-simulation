package prices;

import java.util.Objects;

public class Price implements Comparable<Price> {

    private final int cents;

    public Price(int cents) {

        this.cents = cents;
    }

    public boolean isNegative(){
        if(cents < 0){
            return true;
        } else {
            return false;
        }
    }

    public Price add(Price p2) throws InvalidPriceException{

        if(p2 == null){
            throw new InvalidPriceException("Cannot add null to a Price object ");
        }
        return PriceFactory.makePrice(cents + p2.cents);
    }

    public Price subtract(Price p2) throws InvalidPriceException{

        if(p2 == null){
            throw new InvalidPriceException("Cannot subtract null to a Price object ");
        }
        return PriceFactory.makePrice(cents - p2.cents);
    }

    public Price multiply(int n){

        return PriceFactory.makePrice(cents * n);
    }

    public boolean greaterOrEqual(Price p2) throws InvalidPriceException{

        if(p2 == null){
            throw new InvalidPriceException("Cannot check greater than or equal with a null");
        }
        if(cents >= p2.cents ){
            return true;
        } else {
            return false;
        }
    }

    public boolean lessOrEqual(Price p2) throws InvalidPriceException{

        if(p2 == null){
            throw new InvalidPriceException("Cannot check less than or equal with a null");
        }
        if(cents <= p2.cents){
            return true;
        } else {
            return false;
        }
    }

    public boolean greaterThan(Price p2) throws InvalidPriceException{

        if(p2 == null){
            throw new InvalidPriceException("Cannot check greater than with a null");
        }
        if(cents > p2.cents ){
            return true;
        } else {
            return false;
        }
    }

    public boolean lessThan(Price p2) throws InvalidPriceException{

        if(p2 == null){
            throw new InvalidPriceException("Cannot check less than with a null");
        }
        if(cents < p2.cents ){
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Price price = (Price) o;
        return cents == price.cents;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(cents);
    }

    @Override
    public String toString() {
        return String.format("$%,.2f", cents/100.0);
    }

    @Override
    public int compareTo(Price o) {

        if(o == null){
            return -1;
        }
        if(cents > o.cents){
            return 1;
        } else if(cents < o.cents ) {
            return -1;
        } else {
            return 0;
        }
    }
}

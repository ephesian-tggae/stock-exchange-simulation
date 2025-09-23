package prices;
import java.util.HashMap;
import java.util.Map;


public abstract class PriceFactory {

    private static Map<Integer, Price> priceStore = new HashMap<>();

    public static Price makePrice(int value){

        if (priceStore.containsKey(value)) {
            return priceStore.get(value);
        }

        Price newPrice = new Price(value);
        priceStore.put(value, newPrice);
        return newPrice;
    }

    public static Price makePrice(String stringValueIn) throws InvalidPriceException{

        if (stringValueIn == null || stringValueIn.isEmpty()){
            throw new InvalidPriceException("Invalid price String value" + stringValueIn);
        }

        int count = 0;
        boolean dollarSign = false;
        for(int i = 0; i < stringValueIn.length(); i++){
            char point = stringValueIn.charAt(i);

            //checking if there are more or less than 2-digit cents
            String[] part = stringValueIn.split("\\.");

            if(part.length > 1){
                String rightPart = part[1];
                if(rightPart.length() == 2){
                    continue;
                } else {
                    throw new InvalidPriceException("Invalid price String value " + stringValueIn);
                }
            }

            if(point == '$'){
                if(i != 0){
                    throw new InvalidPriceException("Invalid price String value " + stringValueIn);
                }
                dollarSign = true;
            } else if(point == '-'){
                if(i != 0 && !(dollarSign && i == 1) ){
                    throw new InvalidPriceException("Invalid price String value " + stringValueIn);
                }
            } else if(point == '.'){
                count += 1;
            } else if(count > 1){
                throw new InvalidPriceException("Invalid price String value " + stringValueIn);
            }else if(!Character.isDigit(point)){
                throw new InvalidPriceException("Invalid price String value " + stringValueIn);
            }
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < stringValueIn.length(); i++){
            char currChar = stringValueIn.charAt(i);

            if (currChar == '$' || currChar == ',') {
                continue;
            } else {
                result.append(currChar);
            }
        }

        int value;
        if (result.toString().contains(".")){
            double doubleValue = Double.parseDouble(result.toString());
            value = (int) (doubleValue * 100);
        } else {
            value = Integer.parseInt(result.toString());
            value *= 100;
        }

        return makePrice(value);

    }
}

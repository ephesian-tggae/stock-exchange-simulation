package user;
import market.UserNotFoundException;
import tradables.TradableDTO;
import java.util.TreeMap;

public class UserManager {

    private static UserManager instance;
    private final TreeMap<String, User> users;

    private UserManager(){
        users = new TreeMap<>();
    }

    public static UserManager getInstance(){
        if(instance == null) {
            instance = new UserManager();
        }
        return instance;
    }

    public void init(String[] usersId) throws DataValidationException{

        if(usersId == null){
            throw new DataValidationException("The array can't be null");
        }

        for (String userid : usersId) {
            users.put(userid, new User(userid));
        }
    }

    public void updateTradable(String userId, TradableDTO o) throws DataValidationException{

        if(userId == null){
            throw new DataValidationException("UserId can't be null");
        } else if (o == null) {
            throw new DataValidationException("TradableDTO can't be null");
        } else if (!users.containsKey(userId)) {
            throw new DataValidationException("User doesn't exist");
        }

        User user = users.get(userId);
        user.updateTradable(o);
    }

    public User getUser(String userId) throws UserNotFoundException {
        if(users.containsKey(userId)){
            return users.get(userId);
        } else {
            throw new UserNotFoundException("User has not been found");
        }
    }

    @Override
    public String toString() {
        StringBuilder userString = new StringBuilder();

        for (User user : users.values()) {
            userString.append(user.toString()).append("\n");
        }

        return userString.toString();
    }
}

package Machine;

public class User {
    private static User user;
    private static int userId;
    private User(){}

    public static User getUser(int id) {
        if(user==null){
            user = new User();
            user.userId = id;
            User.userId = id;
        }
        return user;
    }

    public static int getUserId() {
        return userId;
    }
}

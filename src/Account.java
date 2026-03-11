public class Account {
    private String id;
    private String password;
    private AccountStatus status;
    public boolean resetPassword(String newPass){
        password=newPass;
        return true;

    }
}

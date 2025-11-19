package desgin_patterns.adapterdp;

public interface BankAPI {
    void getBalanceForUser(String userId);

    void refreshBalance(String userId, double amount);

}

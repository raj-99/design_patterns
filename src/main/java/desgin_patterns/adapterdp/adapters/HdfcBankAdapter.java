package desgin_patterns.adapterdp.adapters;

import desgin_patterns.adapterdp.BankAPI;
import desgin_patterns.adapterdp.HdfcBank;

/**
 * Phonepe owns this class.
 */
public class HdfcBankAdapter implements BankAPI {
    private HdfcBank hdfcBank;

    public HdfcBankAdapter(HdfcBank hdfcBank) {
        this.hdfcBank = hdfcBank;
    }

    @Override
    public void getBalanceForUser(String userId) {
        /**
         * Can you think of using BDP here?
         * 
         */
        System.out.println("getBalanceForUser: HDFC");
        hdfcBank.fetchBalance(userId);
    }

    @Override
    public void refreshBalance(String userId, double amount) {
        System.out.println("refreshBalance: HDFC");
        hdfcBank.editBalance(userId, amount);
    }

}

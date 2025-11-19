package desgin_patterns.adapterdp;

import java.util.Random;

import desgin_patterns.adapterdp.adapters.HdfcBankAdapter;
import desgin_patterns.adapterdp.adapters.YesBankAdapter;

public class Client {
    public static void main(String[] args) {
        // BankAPI bankAPI = new HdfcBankAdapter(new HdfcBank()); //Beans in Springboot. 
        // BankAPI bankAPI = new YesBankAdapter(new YesBank()); -> Another way of doing it. This will change everywhere in code where Phonepe is used.

        /**
         * Make a change in the code, 
         * so that 50% of times I get YesBankAPI Adapter.
         * Rest I get HDFCBankApi Adapter.
         */
        BankAPI bankAPI = getBankAPIInstance();

        
        PhonePe phonePe = new PhonePe(bankAPI);
        phonePe.getBalance("user");
    }

    private static BankAPI getBankAPIInstance() {
        /**
         * Have some probability random number logic to find out... the adapter
         */
        int nextNo = new Random().nextInt(100);
        if(nextNo%2 ==0){
            return new HdfcBankAdapter(new HdfcBank());
        }
        return new YesBankAdapter(new YesBank());
    }
}

/**
 * Represents a Transfer transaction
 */
public class Transfer extends Transaction {

    private Account destAccount;
    private Keypad keypad;

    // Constructor of Transfer Transaction
    public Transfer(int userAccountNumber, ScreenOld atmScreen, BankDatabase atmBankDatabase, Keypad keypad) {
        super(userAccountNumber, atmScreen, atmBankDatabase);
        this.keypad = keypad;
    }

    @Override
    public void execute() {
        Account target;
        double amount;
        do {
            target = promptAccount();
        } while (target == null);
        do {
            amount = promptAmount();
        } while (amount == 0);

        getBankDatabase().getAccount(getAccountNumber()).debit(amount);
        target.creditNow(amount);

        getScreen().displayMessage("Successfully transferred ");
        getScreen().displayDollarAmount(amount);
        getScreen().displayMessage(" to " + target.getAccountNumber());

    }


    private Account promptAccount() {
        getScreen().displayMessage("Please enter the account you want to transfer to: ");
        int destAccountNumber = keypad.getInput();
        destAccount = getBankDatabase().getAccount(destAccountNumber);
        if (destAccount == null) {
            getScreen().displayMessageLine("Please input a valid account number");
        } else if (destAccountNumber == getAccountNumber()){
            getScreen().displayMessageLine("You cannot transfer to your own account");
        }
        return destAccount;
    }

    private double promptAmount() {
        getScreen().displayMessage("Please enter the amount you want to transfer: ");
        double amount = keypad.getDoubleInput();
        Account thisAccount=getBankDatabase().getAccount(getAccountNumber());
        if (thisAccount instanceof CurrentAccount ? amount > thisAccount.getAvailableBalance() + ((CurrentAccount) thisAccount).getOverdrawnLimit() : amount > thisAccount.getAvailableBalance()) {
            getScreen().displayMessageLine("You cannot transfer more than your balance!");
            getScreen().displayMessageLine("Your available balance: HK$" + getBankDatabase().getAccount(getAccountNumber()).getAvailableBalance());
            return 0;
        } else return amount;
    }
}

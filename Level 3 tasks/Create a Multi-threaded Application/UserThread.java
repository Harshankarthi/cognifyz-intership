class UserThread extends Thread {
    BankAccount account;

    UserThread(BankAccount account, String name) {
        super(name);
        this.account = account;
    }

    public void run() {
        account.deposit(500);
        account.withdraw(700);
    }
}

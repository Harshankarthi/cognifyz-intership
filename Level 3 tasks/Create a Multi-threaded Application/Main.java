public class Main {
    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        UserThread t1 = new UserThread(account, "User-1");
        UserThread t2 = new UserThread(account, "User-2");
        UserThread t3 = new UserThread(account, "User-3");

        t1.start();
        t2.start();
        t3.start();
    }
}

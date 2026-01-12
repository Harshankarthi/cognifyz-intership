class BankAccount {
    private int balance = 1000;

    // synchronized method
    public synchronized void deposit(int amount) {
        balance += amount;
        System.out.println(Thread.currentThread().getName()
                + " deposited " + amount
                + " | Balance: " + balance);
    }

    // synchronized block
    public void withdraw(int amount) {
        synchronized (this) {
            if (balance >= amount) {
                balance -= amount;
                System.out.println(Thread.currentThread().getName()
                        + " withdrew " + amount
                        + " | Balance: " + balance);
            } else {
                System.out.println(Thread.currentThread().getName()
                        + " - Insufficient balance");
            }
        }
    }
}

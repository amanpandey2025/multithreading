package synchronization;

public class test {
    public static void main(String[] args) {
        BankAccount bankAccount = new BankAccount();
        Runnable task = new Runnable() {
            @Override
            public void run() {
                bankAccount.withdraw(200);
            }
        };
        Thread t1 = new Thread(task,"task 1");
        Thread t2 = new Thread(task,"task 2");
        t1.start();
        t2.start();
    }
}

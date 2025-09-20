package synchronization;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccount {
    private  int balance = 500;
    private Lock lock = new ReentrantLock();

    public  void withdraw(int amount){
        System.out.println(Thread.currentThread() .getName()+ "processing your request....");
        try{

            if (lock.tryLock()) {

               try{
                   if (balance>=amount){
                       System.out.println(Thread.currentThread().getName()+"withdrawing "+amount);
                       Thread.sleep(3000);
                       balance -= amount;
                       System.out.println(Thread.currentThread().getName()+"completed withdraw of:"+amount+" remaining balance is : "+balance);

                   }else {
                       System.out.println("no balance :");
                   }
               } catch (Exception e) {
                   throw new RuntimeException(e);
               }finally {
                   lock.unlock();
               }
            }

        } catch (Exception e) {
            System.out.println(e);
        }

    }
}

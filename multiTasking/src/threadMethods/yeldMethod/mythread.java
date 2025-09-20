package threadMethods.yeldMethod;

public class mythread extends Thread {
    public mythread(String name){
        super(name);
    }
    @Override
    public void run() {
        for (int i = 1; i <=5; i++) {
            System.out.println(Thread.currentThread().getName()+ " "+i);
            Thread.yield();// dusre thread ko bi equal chance do . this i also a hint not strict rule

        }
    }

    public static void main(String[] args) {
        mythread t1 = new mythread("aman");
        mythread t2 = new mythread("pandey");
        t1.start();
        t2.start();

    }
}

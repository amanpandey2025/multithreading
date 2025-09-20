package synchronization;

public class Main {
    public static void main(String[] args) {
        counter counter = new counter(); //both threads have common resources .
        mythread t1 = new mythread(counter);// first thread
        mythread t2 = new mythread(counter);// second thread
        t1.start();
        t2.start();

        try{
            t1.join();
            t2.join();
        }catch (Exception e){
            System.out.println(e);

        }
        System.out.println(counter.getCount());

    }
}

package synchronization;

public class mythread  extends  Thread{

    private counter counter;

    public mythread(counter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        for (int i = 1; i <=100 ; i++) {
            counter.increment();

        }
    }
}

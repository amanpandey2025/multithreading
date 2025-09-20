package threadMethods;

public class myThread extends  Thread{
    public  myThread(String name){
        super(name);
    }
    @Override
    public void run() {
        System.out.println("my thread is running.......");

        for (int i = 1; i < 5; i++) {

            System.out.println(Thread.currentThread().getName()+" Prarioty "+Thread.currentThread().getPriority()+" count :"+i);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e);;
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        myThread low =  new myThread("low ");
        myThread medium =  new myThread("medium ");
        myThread high =  new myThread("high");
        low.setPriority(MIN_PRIORITY);
        medium.setPriority(NORM_PRIORITY);
        high.setPriority(MAX_PRIORITY);
        low.start();
        medium.start();
        high.start();



    }
}

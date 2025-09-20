package threadCommunication;

class sharedResoure{
    private int data;
    private boolean hasData;

    public void produce(int value){

    }
    public void consume(){

    }
}
class  producer implements Runnable{
    private sharedResoure resoure;

    public producer(sharedResoure resoure){
        this.resoure = resoure;
    }

    @Override
    public void run() {
        for (int i = 1; i <10 ; i++) {
            resoure.produce(i);
            System.out.println("produced"+i);
        }

    }
}

class  consumer implements Runnable{
    private sharedResoure resoure;

    public consumer(sharedResoure resoure){
        this.resoure = resoure;
    }

    @Override
    public void run() {
        for (int i = 1; i <10 ; i++) {
            resoure.produce(i);
            System.out.println("produced"+i);
        }

    }
}




public class example {
    public static void main(String[] args) {
        sharedResoure  sharedResoure = new sharedResoure();


    }

}

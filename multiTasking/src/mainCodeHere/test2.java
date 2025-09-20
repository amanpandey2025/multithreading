package mainCodeHere;

public class test2 extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 10000; i++) {
            System.out.println("world");   // 👈 child thread prints world
        }
    }
}


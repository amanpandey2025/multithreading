package executorsFramework;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class main {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(3);
        for (int i = 1; i <=10 ; i++) {
            int finalI = i;
            executorService.submit(()->{
                long result = fact(finalI);
                System.out.println(result);
            });
        }
        executorService.shutdown();


    }

    public static int fact(int num){
        if(num == 1){
            return 1;
        }
        return num * fact(num-1);
    }
}

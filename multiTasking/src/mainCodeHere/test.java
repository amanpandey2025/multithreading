package mainCodeHere;

public class test {
    public static void main(String[] args) {
        test2 t2 = new test2();// this is new state created but not started
        t2.start();// runabble

        for (int i = 0; i < 10000; i++) {
            System.out.println("hello");   // 👈 main thread prints hello
        }
    }
}


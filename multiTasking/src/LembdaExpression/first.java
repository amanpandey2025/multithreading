package LembdaExpression;

import java.util.function.BiConsumer;

public class first {
    public static void main(String[] args) {
        BiConsumer<Integer,Integer> add = (a,b)->System.out.println(a+b);
        add.accept(5,10);

    }

}

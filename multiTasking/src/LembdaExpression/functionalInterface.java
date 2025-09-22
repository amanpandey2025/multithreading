package LembdaExpression;

public class functionalInterface {
   @FunctionalInterface
    interface myfunction{
        void performAction(String message);
        /*
        ye ek SAM (single Abstract method he jisme bs ek single method likha hua he )
        ek hi method he jis ka name performAction he .
         */
    }

    public static void main(String[] args) {
        myfunction myfunction = (String message)->{System.out.println("Message "+message);};/*
        yaha pe performAction ko directly call krva liya gaya he
        */
        myfunction.performAction("hello lembda");
    }
}

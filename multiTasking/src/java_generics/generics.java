package java_generics;

import java.util.ArrayList;

public class generics {
    public static void main(String[] args) {
        pair<Integer,String> pair = new pair<>(30,"Age");
        System.out.print(pair.getKey());
        System.out.println(pair.getValue());


        box<Integer> box = new box<>();
        box.setValue(1212);
        int i = box.getValue();
        System.out.println(i);// this is now type safe , this is the main benefit .

        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("aman pandey");
        arrayList.add("computer_science_Student");
        arrayList.add("final_year_student");
        System.out.println(arrayList);
        //this is type safe . this is the benefit of generics.
    }
    public static class box<T>{
        private T value;

        public T getValue() {
            return value;
        }

        public void setValue(T value) {
            this.value = value;
        }
    }
}


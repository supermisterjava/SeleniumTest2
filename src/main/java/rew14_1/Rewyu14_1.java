package rew14_1;

import java.util.ArrayList;
import java.util.List;

public class Rewyu14_1 {
    public static void main(String[] args) {

//        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8};
//        int[] everNumbers = new int[arr.length];
//        System.out.println(Arrays.toString(arr));
//
//        for (int i = 0; i < arr.length ; i++) {
//            if(arr[i] % 2 == 0) {
//                System.out.println(arr[i]);
//            }
//        }
        List<Integer> ints = List.of(1, 2, 3, 4, 5, 6, 7, 8);
        ArrayList<Integer> evenNumbers = new ArrayList<>();

        for (int i = 0; i < ints.size(); i++) {
            if (ints.get(i) % 2 == 0) {
                evenNumbers.add(ints.get(i));
            }
        }

        System.out.println(evenNumbers);

        List<Integer> intss = List.of(1, 2, 3, 4, 5, 6, 7, 8);
        System.out.println(intss);
        intss.add(9);
        intss.add(9);
        intss.add(9);
        System.out.println(intss);

        intss.remove(1);
        System.out.println(intss);



    }
}

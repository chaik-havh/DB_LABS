package Array;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        Arrayss.Arrayss arr =new Arrayss();
        int []numbers={1,2,13,4,5,8,6,3,15};
        arr.shift_left_delete(numbers,2);
       //    Arrays.sort(numbers);
        arr.Traversal(numbers);

      int result= arr.LinearSearch(numbers,9);
        result = arr.binarySearch(numbers, 0, numbers.length - 1, 13);

//        if(result!=-1)
//        System.out.println("value found at index:"+result);
//        else
//            System.out.println("value not found ! ");

      // System.out.println(Arrays.toString(numbers));

    }



}
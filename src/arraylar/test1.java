package arraylar;

import java.util.Arrays;
import java.util.Scanner;

public class test1 {
    public static void main(String[] args) {
        int [] numbers = {5, 10, 15, 20, 25};
        Scanner scanner = new Scanner(System.in);
//        for (int i= 0 ; i< numbers.length; i ++){
//            System.out.println("Element" + (i+1) + " ");
//            numbers[i]= scanner.nextInt();
//        }
//        for (int num : numbers){
//            System.out.println(num);
//        }


        int min = Arrays.stream(numbers).min().getAsInt();
//        int max = Arrays.stream(numbers).max().getAsInt();
//        double avarege = Arrays.stream(numbers).average().getAsDouble();

    }
}

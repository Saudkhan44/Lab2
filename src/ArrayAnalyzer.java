import java.util.Scanner;

public class ArrayAnalyzer {
    public static void main(String[] args) {
//      Q : 3  Array Analyzer
        Scanner input = new Scanner(System.in);
        // Input array:
        int[] arr = new int[5];
        System.out.println("Input Integers: ");
        for(int i=0; i<arr.length; i++){
            arr[i] = input.nextInt();
        }

        // Calculation:
        int sum = 0;
        int min = arr[0];   int max = arr[0];
        int even = 0;       int odd = 0;
        for(int i=0; i<arr.length; i++){
            sum += arr[i];
            if(arr[i] > max){
                max = arr[i];
            }
            if(arr[i] < min){
                min = arr[i];
            }
            if(arr[i] % 2 == 0){
                even++;
            }else {
                odd++;
            }
        }
        float average = (float)sum / arr.length;
        System.out.println("Sum: "+sum+", Average: "+average+", Max: "+max+
                ", Min: "+min+", Even count: "+even+", Odd count: "+odd);

        // Reverse Array:
        System.out.println("Printing in reverse: ");
        for(int i=arr.length-1; i>=0; i--){
            System.out.print(arr[i]+", ");
        }
    }
}

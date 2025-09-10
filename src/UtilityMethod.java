import java.util.Scanner;

public class UtilityMethod {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();
        System.out.println("Addition: "+add(a, b));
        System.out.println("Sub: "+subtract(a, b));
        System.out.println("Mul: "+multiply(a, b));
        System.out.println("Divide: "+divide(a, b));
        System.out.println("Max: "+maxOfThree(a, b, c));
        System.out.println("IsPrime: ?"+isPrime(a));
    }

    // 1. Add two numbers:
    public static int add (int a, int b){
        int sum = a + b;
        return sum;
    }
    // 2. Subtracting two numbers:
    public static int subtract (int a, int b){
        int subtract = a - b;
        return subtract;
    }
    // 3. Multiply :
    public static long multiply (int a, int b){
        int mul = a * b;
        return mul;
    }
    // 4. Divide:
    public static double divide (int a, int b){
        if(b == 0){
            System.out.println("Not divisible by zero...");
            return Double.NaN;
        }
        double div = (double)a / b;
        return div;
    }
    // 5. maxOfThree :
    public static int maxOfThree (int a, int b, int c){
        if(a >= b && a >= c){
            return a;
        } else if (b >= a && b >= c) {
            return b;
        } else
            return c;
    }
    // 6. Is Prime:
    public static boolean isPrime (int a){
        int count = 0;
        for(int i=2; i<a/2; i++){
            if(a % i == 0){
                return false;
            }
        }
            return true;
    }

}

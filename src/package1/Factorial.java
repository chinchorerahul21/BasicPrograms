package BasiProgramsPractice;

public class Factorial {
    public static long factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        } else {
            return n * factorial(n - 1);
        }
    }

    public static void main(String[] args) {
        int number = 5; // You can change this value
        long result = factorial(number);
        System.out.println("Factorial of " + number + " is: " + result);
    }
}

//public class factorial {
//    public static void main(String[] args) {
//        int num = 5;
//        if (num ==0 || num == 1){
//            fact = 1;
//        } else {
//            for (int i = 1; i <= num; i++) {
//                fact = fact * i;
//            }
//        }
//        System.out.println("Factorial = " + fact);
//    }
//}

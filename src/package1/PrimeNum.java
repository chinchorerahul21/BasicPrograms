package BasiProgramsPractice;

public class PrimeNum {
    public static void main(String[] args) {
        int n = 23;
        boolean flag = false;
        for (int i = 2; i < n/2; i++) {
            if (n % i == 0) {
                flag = true;
            }
        }
        if(flag)
            System.out.println("Not Prime");
        else
            System.out.println("Prime");
    }
}

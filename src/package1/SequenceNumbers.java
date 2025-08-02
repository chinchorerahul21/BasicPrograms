package BasiProgramsPractice;

// Online Java Compiler
// Use this editor to write, compile and run your Java code online
// Input = {1,6,4,5,6,9,10,3,4,5}
// Output = { 4,5,6,
//  3,4,5}
import java.util.ArrayList;
class Main {
    public static void main(String[] args) {
        int[] Input = {1,6,4,5,6,9,10,3,4,5};
        ArrayList<int[]> al = new ArrayList<>();
        for(int i=0;i<Input.length-2;i++) {
            if(Input[i]+1==Input[i+1] && Input[i+1]+1==Input[i+2]){
                al.add(new int[]{Input[i], Input[i+1], Input[i+2]});
            }
        }

        for(int a[] : al) {
            for(int n : a) {
                System.out.print( n);
            }
            System.out.println();
        }
    }
}

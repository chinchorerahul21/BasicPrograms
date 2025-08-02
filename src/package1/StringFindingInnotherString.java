package BasiProgramsPractice;

public class StringFindingInnotherString {
    public static void main(String[] args) {
        String name = "PRATEEKCHANDURAHULCHINCHORERAHULPRATEEKCHANDURAHULCHINCHORE";
        int count =0;
        while(name.contains("RAHULCHINCHORE")) {
            System.out.println(name.indexOf("RAHULCHINCHORE"));
            int index = name.indexOf("RAHULCHINCHORE");
            name = name.substring(index+10);
            count = count + 1;
        }
        System.out.println("count = "+count);
    }
}

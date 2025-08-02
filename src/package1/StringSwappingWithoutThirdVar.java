package BasiProgramsPractice;

public class StringSwappingWithoutThirdVar {
    public static void main(String[] args) {
        String a = "abc";
        String b = "xyzzaa";
        int alen= a.length();
        a= a+b;
        b = a.substring(alen);
        a= a.substring(0, alen);
        System.out.println(b);
        System.out.println(a);
    }
}

package BasiProgramsPractice;

public class SeperateCharsNums {
    public static void main(String[] args) {
         String s = "abcg2hc453gd";
         String digits = "";
        StringBuilder chars = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (Character.isDigit(s.charAt(i))) {
//                digits = digits + s.charAt(i);
                digits= digits.concat(String.valueOf(s.charAt(i)));
            } else {
                chars.append(s.charAt(i));
//                chars.concat(String.valueOf(s.charAt(i)));
            }
        }
        System.out.println("Digits - "+ digits);
        System.out.println("Chars - "+ chars);
    }
}

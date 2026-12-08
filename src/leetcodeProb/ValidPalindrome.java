package leetcodeProb;

public class ValidPalindrome {

    public static void main(String[] args) {

        String s = "A mam A";

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {

            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }

            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }

            char leftChar = Character.toLowerCase(s.charAt(left));
            char rightChar = Character.toLowerCase(s.charAt(right));

            if (leftChar != rightChar) {
                System.out.println(false);
                return;
            }

            left++;
            right--;
        }

        System.out.println(true);
    }
}
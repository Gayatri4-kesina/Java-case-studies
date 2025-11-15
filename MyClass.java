import java.util.Scanner;

class NumberChecker {


    public boolean hasSubsequentDigits(String num, int i) {

        if (num.length() <= 1) return false; 

        if (i == num.length() - 1) return false;

        if (num.charAt(i) == num.charAt(i + 1))
            return true;

        return hasSubsequentDigits(num, i + 1);
    }

    public int countValidNumbers(String[] nums, int index) {

        if (index == nums.length) return 0;

        String current = nums[index].trim();

        if (current.isEmpty()) {  

            return countValidNumbers(nums, index + 1);
        }

        current = current.replace("-", ""); 

        int count = hasSubsequentDigits(current, 0) ? 1 : 0;

        return count + countValidNumbers(nums, index + 1);
    }
}

public class MyClass {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter numbers (end with $):");
        StringBuilder sb = new StringBuilder();

        while (true) {
            String s = sc.next();
            if (s.contains("$")) break;
            sb.append(s).append(" ");
        }

        String[] nums = sb.toString().trim().split("\\s+"); // FIX 3: avoid empty strings

        NumberChecker checker = new NumberChecker();

        int result = checker.countValidNumbers(nums, 0);

        System.out.println(result);

        sc.close();
    }
}

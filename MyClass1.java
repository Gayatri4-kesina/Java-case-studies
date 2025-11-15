import java.util.Scanner;

class DigitSwapper {

    private void swap(char[] arr, int i, int j) {
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public String process(int num) {
        String s = String.valueOf(num);
        int n = s.length();
        char[] arr = s.toCharArray();

        int mid = n / 2;
        
        if (n % 2 == 0) {
            for (int i = 1; i < mid; i += 2) {
                swap(arr, i, i + mid); 
            }
        } else {
            for (int i = 0; i < mid; i += 2) {
                swap(arr, i, i + mid + 1); 
            }
        }

        return new String(arr);
    }
}

public class MyClass1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int num = sc.nextInt();

        DigitSwapper obj = new DigitSwapper();
        String result = obj.process(num);

        System.out.println("Output: " + result);
    }
}

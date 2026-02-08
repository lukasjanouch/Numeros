//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int n = 21;
        int[] fibonacci = new int[n];
        int sum = 1;
        fibonacci[0] = 0;
        fibonacci[1] = 1;
        System.out.print(fibonacci[0] + " " + fibonacci[1] + " ");
        for (int i = 2; i < n; i++) {
            fibonacci[i] = fibonacci[i - 2] + fibonacci[i - 1];
            sum = sum + fibonacci[i];
            if (i < n - 1) {
                System.out.print(fibonacci[i] + " ");
            } else {
                System.out.println(fibonacci[i] + " ");
            }
        }
        float mean = (float) sum / n;
        System.out.println("The mean is " + Math.round(mean * 100.0)/100.0);
        int median = fibonacci[(n + 1) / 2 - 1];
        System.out.println("The median " + median);
    }
}
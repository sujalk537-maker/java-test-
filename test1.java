
import java.util.Scanner;

public class test1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int b = sc.nextInt();

        boolean[] blocked = new boolean[n + 1];
        long[] dp = new long[n + 1];

        for (int i = 0; i < b; i++) {
            int x = sc.nextInt();
            blocked[x] = true;
        }

        dp[0] = 1;

        for (int i = 1; i <= n; i++) {

            if (blocked[i]) {
                dp[i] = 0;
            } else {
                dp[i] = dp[i - 1];

                if (i >= 2) {
                    dp[i] = dp[i] + dp[i - 2];
                }

                dp[i] = dp[i] % 1000000007;
            }
        }

        System.out.println(dp[n]);

        sc.close();
    }
}

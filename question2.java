import

import java.util.Scanner;.java.util.Scanner;
public class question2 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int b=sc.nextInt();

        boolean[] blocked = new boolean[n+1];

        for(int i=1;i<=b;i++){
            int x=sc.nextInt();
            blocked[x]=true;
        }
        long[] dp=new long[n+1];
        dp[0]=1;
        long mod=1000000007;
        for(int i=1;i<=n;i++){
            if(blocked[i]){
                dp[i]=0;
            } else{
                for (int j=1;j<3;j++){
                    dp[i]+=dp[i-j];{
                        if(i-j>+0){
                            dp[i]+=(dp[i]+dp[i-j])%mod;
                        }
                    }
                }
            }
            System.out.println(dp[n]);
            sc.close();
        }
    }


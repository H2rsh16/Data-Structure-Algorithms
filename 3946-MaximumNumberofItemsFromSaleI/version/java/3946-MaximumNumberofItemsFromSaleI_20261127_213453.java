// Last updated: 27/11/2026, 21:34:53
1class Solution {
2    public int maximumSaleItems(int[][] items, int budget) {
3        int n = items.length;
4
5        int[] free = new int[n];
6
7        for(int i = 0; i < n; i++){
8            for(int j = 0; j < n; j++){
9                if(i != j && items[j][0] % items[i][0] == 0){
10                    free[i]++;
11                }
12            }
13        }
14
15        int minPrice = Integer.MAX_VALUE;
16
17        for(int[] item: items){
18            minPrice = Math.min(minPrice, item[1]);
19        }
20
21        int[] dp = new int[budget + 1];
22
23        for (int i = 0; i < n; i++) {
24            int price = items[i][1];
25            int value = 1 + free[i];
26
27            for (int b = budget; b >= price; b--) {
28                dp[b] = Math.max(dp[b], dp[b - price] + value);
29            }
30        }
31
32        int ans = 0;
33
34        for (int b = 0; b <= budget; b++) {
35            int remaining = budget - b;
36
37            ans = Math.max(ans, dp[b] + remaining / minPrice);
38        }
39
40        return ans;
41    }
42}
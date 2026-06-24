import java.util.*;

public class MediaVaultCacheManager {

    public static void optimizeCacheAllocation(int[] sizes, int[] popularity, String[] names, int capacity) {
        int n = sizes.length;
        int[][] dp = new int[n + 1][capacity + 1];

        // Bottom-up computation of the tabulation matrix
        for (int i = 1; i <= n; i++) {
            for (int w = 1; w <= capacity; w++) {
                if (sizes[i - 1] <= w) {
                    dp[i][w] = Math.max(popularity[i - 1] + dp[i - 1][w - sizes[i - 1]], dp[i - 1][w]);
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        System.out.println("Maximum Achievable Content Popularity Score in Cache: " + dp[n][capacity]);
        System.out.println("\nSelected Content Items for Local Caching Node:");
        
        int res = dp[n][capacity];
        int w = capacity;
        for (int i = n; i > 0 && res > 0; i--) {
            if (res == dp[i - 1][w]) {
                continue;
            } else {
                System.out.println("-> Selected: " + names[i - 1] + " (Size: " + sizes[i - 1] + " GB, Popularity: " + popularity[i - 1] + ")");
                res = res - popularity[i - 1];
                w = w - sizes[i - 1];
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("DYNAMIC PROGRAMMING CACHING ENGINE INITIALIZATION (MediaVault Edge Optimizer)\n");
        
        String[] mediaTitles = {"Media_A", "Media_B", "Media_C"};
        int[] fileSizes = {10, 20, 30}; // In Gigabytes
        int[] popularityScores = {60, 100, 120}; // Computed analytics metrics
        int maxCacheCapacity = 50; // Total server storage limit

        System.out.println("Available Platform Media Items:");
        for (int i = 0; i < mediaTitles.length; i++) {
            System.out.println("Title: " + mediaTitles[i] + " (ID: " + i + ") -> Size: " + fileSizes[i] + " GB, Popularity: " + popularityScores[i]);
        }
        
        System.out.println("\nEdge Server Storage Limit: " + maxCacheCapacity + " GB");
        System.out.println("-----------------------------------------------------------------------------------");
        
        optimizeCacheAllocation(fileSizes, popularityScores, mediaTitles, maxCacheCapacity);
        System.out.println("\nProcess finished with exit code 0");
    }
}

import java.util.*;

class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> x = new HashSet<>();
        
        for (int n : nums1) {
            x.add(n);
        }

        HashSet<Integer> y = new HashSet<>();

        for (int n : nums2) {
            if (x.contains(n)) {
                y.add(n);
            }
        }

        int[] a = new int[y.size()];
        int i = 0;

        for (int n : y) {
            a[i++] = n;
        }

        return a;
    }
}

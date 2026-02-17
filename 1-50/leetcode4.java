class Solution {
    public double findMedianSortedArrays(int[] a, int[] b) {
        if (a.length > b.length) return findMedianSortedArrays(b, a);
        
        int n1 = a.length, n2 = b.length;
        int l = 0, r = n1;
        
        while (l <= r) {
            int p1 = (l + r) / 2;
            int p2 = (n1 + n2 + 1) / 2 - p1;
            
            int l1 = (p1 == 0) ? Integer.MIN_VALUE : a[p1 - 1];
            int r1 = (p1 == n1) ? Integer.MAX_VALUE : a[p1];
            int l2 = (p2 == 0) ? Integer.MIN_VALUE : b[p2 - 1];
            int r2 = (p2 == n2) ? Integer.MAX_VALUE : b[p2];
            
            if (l1 <= r2 && l2 <= r1) {
                if ((n1 + n2) % 2 == 0)
                    return (Math.max(l1, l2) + Math.min(r1, r2)) / 2.0;
                else
                    return Math.max(l1, l2);
            } else if (l1 > r2) {
                r = p1 - 1;
            } else {
                l = p1 + 1;
            }
        }
        
        return 0.0;
    }
}

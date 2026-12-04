//Truong Thi My Duyen
class Solution {
    // public double findMedianSortedArrays(int[] nums1, int[] nums2) {
    //     int m = nums1.length;
    //     int n = nums2.length;
    //     int []nums = new int[m+n];

    //     int p1 = 0, p2 = 0, curr = 0;
   
    //     while (p1 < m && p2 < n) {
    //         if (nums1[p1] <= nums2[p2]) {
    //             nums[curr] = nums1[p1];
    //             curr++;
    //             p1++;
    //         }
    //         else {
    //             nums[curr] = nums2[p2];
    //             curr++;
    //             p2++;
    //         }
    //     }

    //     while (p1 < m) {
    //         nums[curr] = nums1[p1];
    //         curr++;
    //         p1++;
    //     }

    //     while (p2 < n) {
    //         nums[curr] = nums2[p2];
    //         curr++;
    //         p2++;
    //     }

    //     if ((m+n) % 2 != 0) return (double)nums[(m+n)/2];
    //     else {
    //         int mid = (m+n)/2;
    //         return (double)(nums[mid-1]+nums[mid])/2;
    //     }
    // }

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        
        if (m > n) return findMedianSortedArrays(nums2, nums1);

        int total = m + n;
        int half = (total+1) / 2;

        int left = 0, right = m;

        while (left <= right) {
            int i = left + (right-left)/2;
            int j = half - i;

            int L1 = i == 0 ? Integer.MIN_VALUE : nums1[i-1];
            int R1 = i == m ? Integer.MAX_VALUE : nums1[i];

            int L2 = j == 0 ? Integer.MIN_VALUE : nums2[j - 1];
            int R2 = j == n ? Integer.MAX_VALUE : nums2[j];

             if (L1 <= R2 && L2 <= R1) {
                if (total % 2 != 0) {
                    return Math.max(L1, L2);
                }

                return ((double) Math.max(L1, L2)
                        + Math.min(R1, R2)) / 2;
            }

            if (L1 > R2) {
                right = i - 1;
            } else {
                left = i + 1;
            }
        }

        throw new IllegalArgumentException("Invalid input");
    }
}

//Truong Thi My Duyen
class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        int []nums = new int[m+n];

        int p1 = 0, p2 = 0, curr = 0;
   
        while (p1 < m && p2 < n) {
            if (nums1[p1] <= nums2[p2]) {
                nums[curr] = nums1[p1];
                curr++;
                p1++;
            }
            else {
                nums[curr] = nums2[p2];
                curr++;
                p2++;
            }
        }

        while (p1 < m) {
            nums[curr] = nums1[p1];
            curr++;
            p1++;
        }

        while (p2 < n) {
            nums[curr] = nums2[p2];
            curr++;
            p2++;
        }

        if ((m+n) % 2 != 0) return (double)nums[(m+n)/2];
        else {
            int mid = (m+n)/2;
            return (double)(nums[mid-1]+nums[mid])/2;
        }
    }
}

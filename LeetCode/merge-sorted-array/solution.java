
class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {

        int i = m - 1; // last valid ele of num1 not 0 it is 3
        int j = n - 1; // last ele of num2
        int k = m + n - 1;// last position of num1 (0)

        while (j >= 0) {

            if (i >= 0 && nums1[i] > nums2[j]) {
                nums1[k] = nums1[i];
                i--;
            } else {
                nums1[k] = nums2[j];
                j--;
            }

            k--;
        }
    }
}

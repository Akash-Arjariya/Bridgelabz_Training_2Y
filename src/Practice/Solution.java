package Practice;

import java.util.Arrays;
import java.util.Scanner;

class Solution {
    static void main() {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter number of elements in sorted array: ");
        int n = sc.nextInt();
        int[] nums = new int[n];
        System.out.println("Enter the sorted elements: ");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        // Read the target value
        System.out.print("Enter target value: ");
        int target = sc.nextInt();

        // 2. Instantiate the class to call the instance method
        Solution solver = new Solution();
        int[] result = solver.searchRange(nums, target);
        System.out.println("First and Last Position: " + Arrays.toString(result));
        sc.close();
    }


    public int[] searchRange(int[] nums, int target) {
        int first = -1, last = -1;
        int l = 0, r = nums.length - 1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (nums[mid] == target) {
                first = mid;
                r = mid - 1;
            }
            else if (nums[mid] < target) {
                l = mid + 1;
            }
            else {
                r = mid - 1;
            }
        }
        l = 0;
        r = nums.length - 1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (nums[mid] == target) {
                last = mid;
                l = mid + 1;
            }
            else if (nums[mid] < target) {
                l = mid + 1;
            }
            else {
                r = mid - 1;
            }
        }
        return new int[]{first, last};
    }
}



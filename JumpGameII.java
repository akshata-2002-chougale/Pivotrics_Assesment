package com.pivotrics;

import java.util.*;

public class JumpGameII {

    public static int minJumps(int[] nums) {
        int jumps = 0;
        int currentEnd = 0;
        int farthest = 0;

        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);

            if (i == currentEnd) {
                jumps++;
                currentEnd = farthest;
            }
        }

        return jumps;
    }

    public static void main(String[] args) {

        // Example 1
        int[] nums1 = {2, 4, 1, 1, 1, 1};
        System.out.println("Input: " + Arrays.toString(nums1));
        System.out.println("Output: " + minJumps(nums1));
        System.out.println();

        // Example 2
        int[] nums2 = {2, 1, 2, 1, 0};
        System.out.println("Input: " + Arrays.toString(nums2));
        System.out.println("Output: " + minJumps(nums2));
    }
}

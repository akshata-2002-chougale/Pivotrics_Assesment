package com.pivotrics;

import java.util.Arrays;

public class TwoSum {

	public static int[] twoSum(int[] nums, int target) {

		for (int i = 0; i < nums.length; i++) {
			for (int j = i + 1; j < nums.length; j++) {

				if (nums[i] + nums[j] == target) {
					return new int[] { i, j };
				}
			}
		}
		return new int[] { -1, -1 };
	}

	public static void main(String[] args) {

		int[] nums1 = { 3, 4, 5, 6 };
		int target1 = 7;
		System.out.println(Arrays.toString(twoSum(nums1, target1)));

		int[] nums2 = { 4, 5, 6 };
		int target2 = 10;
		System.out.println(Arrays.toString(twoSum(nums2, target2)));

		int[] nums3 = { 5, 5 };
		int target3 = 10;
		System.out.println(Arrays.toString(twoSum(nums3, target3)));
	}
}

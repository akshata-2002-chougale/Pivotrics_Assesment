package com.pivotrics;

import java.util.Arrays;

public class ProductOfArrayExceptSelf {

	public static int[] productExceptSelf(int[] nums) {
		int n = nums.length;
		int[] output = new int[n];

		output[0] = 1;
		for (int i = 1; i < n; i++) {
			output[i] = output[i - 1] * nums[i - 1];
		}

		int rightProduct = 1;
		for (int i = n - 1; i >= 0; i--) {
			output[i] = output[i] * rightProduct;
			rightProduct = rightProduct * nums[i];
		}

		return output;
	}

	public static void main(String[] args) {

		// Example 1
		int[] nums1 = { 1, 2, 4, 6 };
		int[] result1 = productExceptSelf(nums1);
		System.out.println("Output 1: " + Arrays.toString(result1));

		// Example 2
		int[] nums2 = { -1, 0, 1, 2, 3 };
		int[] result2 = productExceptSelf(nums2);
		System.out.println("Output 2: " + Arrays.toString(result2));
	}
}

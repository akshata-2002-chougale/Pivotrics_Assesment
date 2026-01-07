package com.pivotrics;

import java.util.*;

public class SearchInRotatedSortedArray {

	public static int search(int[] nums, int target) {
		int left = 0, right = nums.length - 1;

		while (left <= right) {
			int mid = left + (right - left) / 2;

			if (nums[mid] == target) {
				return mid;
			}

			if (nums[left] <= nums[mid]) {
				if (target >= nums[left] && target < nums[mid]) {
					right = mid - 1;
				} else {
					left = mid + 1;
				}
			} else {
				if (target > nums[mid] && target <= nums[right]) {
					left = mid + 1;
				} else {
					right = mid - 1;
				}
			}
		}

		return -1;
	}

	public static void main(String[] args) {

		// Example 1
		int[] nums1 = { 3, 4, 5, 6, 1, 2 };
		int target1 = 1;
		System.out.println("Input: " + Arrays.toString(nums1) + ", target = " + target1);
		System.out.println("Output: " + search(nums1, target1));
		System.out.println();

		// Example 2
		int[] nums2 = { 3, 5, 6, 0, 1, 2 };
		int target2 = 4;
		System.out.println("Input: " + Arrays.toString(nums2) + ", target = " + target2);
		System.out.println("Output: " + search(nums2, target2));
	}
}

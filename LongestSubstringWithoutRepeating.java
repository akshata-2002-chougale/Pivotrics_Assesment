package com.pivotrics;

import java.util.*;

public class LongestSubstringWithoutRepeating {

	public static int lengthOfLongestSubstring(String s) {
		Set<Character> set = new HashSet<>();
		int left = 0, maxLength = 0;

		for (int right = 0; right < s.length(); right++) {
			char current = s.charAt(right);

			while (set.contains(current)) {
				set.remove(s.charAt(left));
				left++;
			}

			set.add(current);
			maxLength = Math.max(maxLength, right - left + 1);
		}

		return maxLength;
	}

	public static void main(String[] args) {

		// Example 1
		String s1 = "zxyzxyz";
		System.out.println("Input: " + s1);
		System.out.println("Output: " + lengthOfLongestSubstring(s1));
		System.out.println();

		// Example 2
		String s2 = "xxxx";
		System.out.println("Input: " + s2);
		System.out.println("Output: " + lengthOfLongestSubstring(s2));
	}
}

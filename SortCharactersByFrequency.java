package com.pivotrics;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SortCharactersByFrequency {

	public static String frequencySort(String s) {
		
		Map<Character, Integer> freqMap = new HashMap<>();
		for (char c : s.toCharArray()) {
			freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
		}

		
		List<Map.Entry<Character, Integer>> list = new ArrayList<>(freqMap.entrySet());
		list.sort((a, b) -> b.getValue() - a.getValue());

		// Step 3: Build result
		StringBuilder result = new StringBuilder();
		for (Map.Entry<Character, Integer> entry : list) {
			char ch = entry.getKey();
			int count = entry.getValue();
			for (int i = 0; i < count; i++) {
				result.append(ch);
			}
		}

		return result.toString();
	}

	public static void main(String[] args) {

		// Example 1
		String s1 = "tree";
		System.out.println("Input: " + s1);
		System.out.println("Output: " + frequencySort(s1));
		System.out.println();

		// Example 2
		String s2 = "cccaaa";
		System.out.println("Input: " + s2);
		System.out.println("Output: " + frequencySort(s2));
		System.out.println();

		// Example 3
		String s3 = "Aabb";
		System.out.println("Input: " + s3);
		System.out.println("Output: " + frequencySort(s3));
	}
}

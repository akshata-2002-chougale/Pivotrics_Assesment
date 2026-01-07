package com.pivotrics;

import java.util.*;

public class LastStoneWeight {

	public static int lastStoneWeight(int[] stones) {

		PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

		for (int stone : stones) {
			maxHeap.add(stone);
		}

		while (maxHeap.size() > 1) {
			int y = maxHeap.poll();
			int x = maxHeap.poll();
			if (y > x) {
				maxHeap.add(y - x);
			}
		}

		return maxHeap.isEmpty() ? 0 : maxHeap.poll();
	}

	public static void main(String[] args) {

		// Example 1
		int[] stones1 = { 2, 3, 6, 2, 4 };
		System.out.println("Input: " + Arrays.toString(stones1));
		System.out.println("Output: " + lastStoneWeight(stones1));
		System.out.println();

		// Example 2
		int[] stones2 = { 1, 2 };
		System.out.println("Input: " + Arrays.toString(stones2));
		System.out.println("Output: " + lastStoneWeight(stones2));
	}
}

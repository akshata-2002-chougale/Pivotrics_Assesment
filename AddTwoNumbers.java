package com.pivotrics;

import java.util.ArrayList;
import java.util.List;

public class AddTwoNumbers {

	static class ListNode {
		int val;
		ListNode next;

		ListNode(int val) {
			this.val = val;
			this.next = null;
		}
	}

	public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {

		ListNode dummy = new ListNode(0);
		ListNode current = dummy;
		int carry = 0;

		while (l1 != null || l2 != null || carry != 0) {
			int sum = carry;

			if (l1 != null) {
				sum += l1.val;
				l1 = l1.next;
			}

			if (l2 != null) {
				sum += l2.val;
				l2 = l2.next;
			}

			carry = sum / 10;
			current.next = new ListNode(sum % 10);
			current = current.next;
		}

		return dummy.next;
	}

	public static void printList(ListNode head) {
		List<Integer> result = new ArrayList<>();

		while (head != null) {
			result.add(head.val);
			head = head.next;
		}

		System.out.println(result);
	}

	public static void main(String[] args) {

		// Example 1
		ListNode l1 = new ListNode(1);
		l1.next = new ListNode(2);
		l1.next.next = new ListNode(3);

		ListNode l2 = new ListNode(4);
		l2.next = new ListNode(5);
		l2.next.next = new ListNode(6);

		printList(addTwoNumbers(l1, l2)); // [5, 7, 9]

		// Example 2
		ListNode a = new ListNode(9);
		ListNode b = new ListNode(9);

		printList(addTwoNumbers(a, b)); // [8, 1]
	}
}

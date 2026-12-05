/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

//Truong Thi My Duyen
// class Solution {
//     public ListNode removeNthFromEnd(ListNode head, int n) {
//         int cnt = 0;
//         ListNode runner = head;

//         while (runner != null) {
//             cnt++;
//             runner = runner.next;
//         }

//         if (cnt == n) return head.next;

//         cnt = cnt - n - 1;

//         runner = head;
//         while (cnt > 0) {
//             runner = runner.next;
//             cnt--;
//         }
        
//         runner.next = runner.next.next;

//         return head;
//     }
// }

class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0, head);

        ListNode slow = dummy;
        ListNode fast = dummy;

        for (int i = 0; i < n; i++) {
            fast = fast.next;
        }

        while (fast.next != null) {
            slow = slow.next;
            fast = fast.next;
        }

        slow.next = slow.next.next;

        return dummy.next;
    }
}

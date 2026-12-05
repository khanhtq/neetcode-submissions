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
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int cnt = 0;
        ListNode runner = head;

        while (runner != null) {
            cnt++;
            runner = runner.next;
        }

        if (cnt == n) return head.next;

        cnt = cnt - n - 1;

        runner = head;
        while (cnt > 0) {
            runner = runner.next;
            cnt--;
        }
        
        runner.next = runner.next.next;

        return head;
    }
}

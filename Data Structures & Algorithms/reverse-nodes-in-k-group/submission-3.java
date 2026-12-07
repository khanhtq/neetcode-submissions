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
//     public ListNode reverseKGroup(ListNode head, int k) {
//         Deque<ListNode> st = new ArrayDeque<>();
//         ListNode dummy = new ListNode(0);
//         ListNode ans = dummy;

//         while (head != null) {
//             ListNode groupStart = head;

//             while (head != null && st.size() < k) {
//                 st.push(head);
//                 head = head.next;
//             }

//             if (st.size() < k) {
//                 ans.next = groupStart;
//                 break;
//             }

//             while (!st.isEmpty()) {
//                 ans.next = st.pop();
//                 ans = ans.next;
//             }

//             ans.next = head;
//         }

//         return dummy.next;
//     }
// }

class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
       ListNode dummy = new ListNode(0, head);
       ListNode groupPrev = dummy;

       while (true) {
        ListNode Kth = getKth(groupPrev, k);

        if (Kth == null) break;
        
        ListNode groupNext = Kth.next;

        ListNode prev = groupNext;
        ListNode curr = groupPrev.next;

        while (curr != groupNext) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        ListNode temp = groupPrev.next;
        groupPrev.next = Kth;
        groupPrev = temp;
       }

       return dummy.next;
    }

    private ListNode getKth(ListNode curr, int k) {
        while (curr != null && k > 0) {
            curr = curr.next;
            k--;
        }

        return curr;
    }
}

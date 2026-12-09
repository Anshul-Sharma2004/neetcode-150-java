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

class Solution {
    public ListNode getMid(ListNode head){
        ListNode slow = head;
        ListNode fast = head;
        while(fast != null){
            fast = fast.next;
            if(fast != null){
                fast = fast.next;
                slow = slow.next;
            }
        }
        return slow;
    }

    public ListNode reverse(ListNode head){
        ListNode prev= null;
        ListNode curr= head;
        while(curr !=null){
            ListNode forward=curr.next;
            curr.next=prev;
            prev=curr;
            curr=forward;
        }

        return prev;

    }

    public void reorderList(ListNode head) {
        if(head == null || head.next == null) return;
        ListNode mid=getMid(head);
        ListNode second = mid.next;
        mid.next = null;
        second=reverse(second);
        ListNode first = head;
        while (second != null){
            ListNode headValue = first.next;
            ListNode secondHeadValue = second.next;

            first.next= second;
            second.next = headValue;
            first = headValue;
            second = secondHeadValue;
        }
    }
}

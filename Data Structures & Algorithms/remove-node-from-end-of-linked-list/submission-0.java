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
    public ListNode removeNthFromEnd(ListNode head, int n) {
          ListNode nullDummy= new ListNode(0, head);
        ListNode currentPos =nullDummy;
        ListNode prevPos = nullDummy;

        for(int i=1; i<=n; i++){
            currentPos= currentPos.next;
        }


        while(currentPos.next != null){
            currentPos= currentPos.next;
            prevPos=prevPos.next;
        }

        int result=prevPos.val;
        prevPos.next=prevPos.next.next;
        return nullDummy.next;

    }
}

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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        int carry=0;
        int sum=0;
        ListNode Dummy=new ListNode(-1);
        ListNode currPos=Dummy;
        ListNode prevPos=Dummy;
        while(l1 != null || l2 !=null || carry !=0){
            int list1Val = (l1 != null) ? l1.val : 0;
            int list2Val = (l2 != null) ? l2.val : 0;
            sum = list1Val + list2Val + carry;
            int digit= sum/10;
            int res=sum%10;
            carry=digit;
            currPos.next=new ListNode(res);
            currPos= currPos.next;
            if(l1 !=null ){
                l1=l1.next;
            }
            if(l2 !=null){
                l2= l2.next;
            }
        }
        return Dummy.next;
    }
}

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
    public ListNode deleteDuplicates(ListNode head) {
        
        if(head == null || head.next == null)
        {
            return head;
        }
        ListNode r=head;
        ListNode l= new ListNode(0);
        int x=head.val;
        head=l;
        

        while(r!=null && r.next != null)
        {
            if(r.val == r.next.val)
            {
                x=r.val;
                while(r!=null && r.val == x )
                {
                    r=r.next;
                }
                continue;
            }
            else
            {
                l.next=r;
                l=r;
                r=r.next;
                l.next=null;
            }
        }
        if(r != null)
        {
            l.next=r;
        }
        return head.next;
    }
}
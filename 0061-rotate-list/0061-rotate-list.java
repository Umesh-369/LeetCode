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
    public ListNode rotateRight(ListNode head, int k) {
       if(head==null || head.next==null)return head;
      
        ListNode temp=head;
        int count=1;
        while(temp.next!=null){
           temp=temp.next;
           count++;
        }
       k=k%count;
       if(k==0)return head;

        ListNode tail=temp.next;
        temp.next=head;

        int target=count-k;
        temp=head;
        for(int i=1;i<target;i++){
           temp=temp.next;    
        }
        head=temp.next;
        temp.next=null;
        return head;
    }
}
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
    public ListNode mergeTwoLists(ListNode h1, ListNode h2) {
        if(h1==null)return h2;
        if(h2==null)return h1;
        ListNode h3=null;
        ListNode temp=null;
        while(h1!=null && h2!=null){
            
            if(h1.val<h2.val){
               if(h3==null){
                  h3=h1;
                  temp=h1;
               }
               else{
                temp.next=h1;
               temp=temp.next;
               }
              h1=h1.next;
             }
           else{
                if(h3==null){
                    h3=h2;
                    temp=h2;
                }
                else{
                temp.next=h2;
                temp=temp.next;
                }
            h2=h2.next;
            }
        }

        if(h1!=null)temp.next=h1;
        if(h2!=null)temp.next=h2;

        return h3;
    }
}
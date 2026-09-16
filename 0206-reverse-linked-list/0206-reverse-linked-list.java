
class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode prev = null,temp = head, next = null;
        while(temp != null)
        {
            next = temp.next;
            temp.next = prev;
            prev = temp;
            temp = next;
        }
        head = prev;
        return head;
  
    }
}
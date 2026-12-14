/**
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */

class Solution {
    fun removeNthFromEnd(head: ListNode?, n: Int): ListNode? {
       var length = 0
       var cur = head
       while(cur != null){
        length++
        cur = cur.next
       }

       if(length == n){
        return head?.next
       }

       var node = length - n
        cur = head
        var i = 0
        while(cur != null){
            if(i == node - 1){
                cur.next = cur.next?.next
            }
            i++
            cur = cur.next
        }

        return head
    }
}

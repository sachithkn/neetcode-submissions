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

        if(length-n == 0){
            return head?.next
        }
        //4-2

        var i = 0
        cur = head
        while(cur != null){
            if(i+1 == length - n ){
                cur.next = cur.next?.next
            }
            i++
            cur = cur.next
        }

        return head
    }
}

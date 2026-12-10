/**
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */

class Solution {
    fun reorderList(head: ListNode?): Unit {
        var slow = head
        var fast = head

        while(slow != null && fast != null && fast.next != null) {
            slow = slow.next
            fast = fast.next?.next
        }

        var mid = slow?.next
        var rev:ListNode? = null
        slow?.next = null
        while(mid != null){
            val temp = mid.next
            mid.next = rev
            rev = mid
            mid = temp
        }

        var cur = head
        while(cur != null && rev != null){
            val temp1 = cur.next
            val temp2 = rev.next

            cur.next = rev
            rev.next = temp1

            cur = temp1
            rev = temp2
        }
    
    }
}

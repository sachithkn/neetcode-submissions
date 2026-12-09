/**
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */

class Solution {
    fun reorderList(head: ListNode?): Unit {
        var slow:ListNode? = head
        var fast:ListNode? = head
        while(slow != null && fast != null && fast.next != null){
            slow = slow.next
            fast = fast.next!!.next
        }

        var mid:ListNode? = slow?.next
        var reverse:ListNode? = null
        slow?.next = null
        while(mid != null){
            var temp = mid.next
            mid!!.next = reverse
            reverse = mid
            mid = temp
        }

        var cur:ListNode? = head
        //0,6,5,4,3
        //6,1,2,3,4,5,6
        while(cur != null && reverse != null){
            var temp1 = cur.next //1,2,3,4,5,6
            var temp2 = reverse.next //5,4,3

            cur!!.next = reverse
            reverse.next = temp1
            
            cur = temp1
            reverse = temp2
        }

    
    }
}

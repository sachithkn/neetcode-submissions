/**
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */

class Solution {
    fun addTwoNumbers(l1: ListNode?, l2: ListNode?): ListNode? {

        var res:ListNode? = ListNode(0)
        var result = res
        var rem = 0
        var one = l1
        var two = l2
        while(one != null || two != null || rem > 0){
            var total = (one?.`val` ?: 0) + (two?.`val` ?: 0) + rem
            var qu = total%10
            rem = total/10
            if(res != null){
                res?.next = ListNode(qu)
                res = res?.next
            }
            one = one?.next
            two = two?.next
        }

        return result?.next
    }
}

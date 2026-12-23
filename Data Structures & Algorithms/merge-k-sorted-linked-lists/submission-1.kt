/**
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */

class Solution {
    fun mergeKLists(lists: Array<ListNode?>): ListNode? {
        var heap = PriorityQueue<ListNode>(
            compareBy{ it.`val` }
        )
        for(node in lists){
            if(node != null){
                heap.offer(node)
            }
        }

        var dummy:ListNode? = ListNode(0)
        var current = dummy

        while(heap.isNotEmpty()){
            var node = heap.poll()

            var next = node.next
            current?.next = node
            current = current?.next

            if(next != null){
                heap.offer(next)
            }
        }

        return dummy?.next
    }
}

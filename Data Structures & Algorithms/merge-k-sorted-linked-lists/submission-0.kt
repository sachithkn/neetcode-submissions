/**
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */

class Solution {
    fun mergeKLists(lists: Array<ListNode?>): ListNode? {
        var res:ListNode? = ListNode(0)
        var result = res
        var isLinked = true

        while(isLinked){
            var smallestIndex = -1
            var smallest = Int.MAX_VALUE
            isLinked = false
            for(i in 0 until lists.size){
                var node = lists[i]
                if(node != null){
                    isLinked = true
                    if(node.`val` < smallest){
                        smallest = node.`val`
                        smallestIndex = i
                    }
                }
            }
            if(isLinked){
                res?.next = ListNode(smallest)
                if(smallestIndex > -1 && smallestIndex < lists.size){
                    lists[smallestIndex] = lists[smallestIndex]?.next 
                }
                res = res?.next
            }
        }

        return result?.next
    }
}

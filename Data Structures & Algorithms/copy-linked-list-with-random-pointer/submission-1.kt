/*
// Definition for a Node.
class Node(var `val`: Int) {
    var next: Node? = null
    var random: Node? = null
}
*/

class Solution {
    fun copyRandomList(head: Node?): Node? {
        var cur = head
        val map = mutableMapOf<Node?,Node?>()
        while(cur != null){
            val node = Node(cur.`val`)
            map[cur] = node
            cur = cur.next
        }

        cur = head
        while(cur != null){
            var copy:Node? = map[cur]
            copy?.next = map[cur.next]
            copy?.random = map[cur.random]
            cur = cur.next
        }


       return map[head]
    }
}

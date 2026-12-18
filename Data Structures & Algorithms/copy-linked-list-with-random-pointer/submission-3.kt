/*
// Definition for a Node.
class Node(var `val`: Int) {
    var next: Node? = null
    var random: Node? = null
}
*/

class Solution {
    fun copyRandomList(head: Node?): Node? {
        var map = mutableMapOf<Node?,Node?>()
        var cur = head
        while(cur != null){
            var node = map.getOrPut(cur!!){
                Node(cur!!.`val`)
            }
            map[cur] = node
            if(cur.next != null){
                map[cur?.next] = map.getOrPut(cur?.next!!){
                    Node(cur?.next!!.`val`)
                }
            }
            if(cur.random != null){
                map[cur?.random] = map.getOrPut(cur?.random!!){
                    Node(cur?.random!!.`val`)
                }
            }
            node?.next = cur.next?.let { map[it] }
            node?.random = cur.random?.let { map[it] }

            cur = cur?.next
        }

        return map[head]
    }
}

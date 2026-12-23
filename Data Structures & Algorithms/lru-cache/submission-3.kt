class LRUCache {
    var cache:MutableMap<Int,Int>? = null

    constructor(capacity:Int){
        cache = object : LinkedHashMap<Int, Int>(capacity,0.75f,true) {
            override fun removeEldestEntry(eldest: MutableMap.MutableEntry<Int, Int>?): Boolean {
                return size > capacity
            }
        }
    }

    fun get(key: Int): Int {
        return cache?.getOrDefault(key, -1) ?: -1
    }

    fun put(key: Int, value: Int) {
        cache?.put(key,value)
    }
}

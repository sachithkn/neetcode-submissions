class Solution {
    fun findDuplicate(nums: IntArray): Int {
        var list = mutableListOf<Int>()
        for(num in nums){
            if(list.contains(num)){
                return num
            }
            list.add(num)
        }
        return -1
    }
}

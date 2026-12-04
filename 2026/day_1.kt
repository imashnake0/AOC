fun main() {
    val frequencyMap = hashMapOf<Int, Int>()

    input.forEach {
        if (frequencyMap[it] == null) {
            frequencyMap[it] = 1
        } else {
            frequencyMap[it] = frequencyMap[it]!! + 1
        }
    }

    val sortedMap = frequencyMap.toList().sortedBy { it.second }
    
    println(sortedMap[sortedMap.lastIndex].first * 
            sortedMap[sortedMap.lastIndex - 1].first * 
            sortedMap[sortedMap.lastIndex - 2].first)
    
    println(sortedMap[0].first * 
            sortedMap[1].first * 
            sortedMap[2].first)
    
    println(sortedMap)
}

val input = emptyListOf<Int>()

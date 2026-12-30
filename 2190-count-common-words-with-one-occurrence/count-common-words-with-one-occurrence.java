class Solution {
    public int countWords(String[] words1, String[] words2) {
        //Using two map to count freq of each string
        Map<String, Integer> map1 = new HashMap<>();
        Map<String, Integer> map2 = new HashMap<>();

        // counting each string occurance in word1
        for(String s: words1){
            map1.put(s, map1.getOrDefault(s, 0)+ 1);
        }
        // similarlily counting each string occur in word2
        for(String s: words2){
            map2.put(s, map2.getOrDefault(s, 0)+ 1);
        }

        int count = 0; // it count common string in both word1 and word2
        for(Map.Entry<String, Integer> e: map1.entrySet()){
            // e.getValue == 1 check string that occurnce is 1 in word1
            // map2.getOrDefault(e.getKey(),0) == 1 check  word1 string contain in map 2 that occur is 1
            if(e.getValue()==1 && map2.getOrDefault(e.getKey(),0)== 1){
                count++;
            }
        }
        return count;
    }
}
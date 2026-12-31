import java.util.*;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String ,List<String>> map = new HashMap<>();
        for(String str : strs){
            char [] arr = str.toCharArray();
            Arrays.sort(arr);
            String sort_str = new String(arr);

            if(map.containsKey(sort_str)){
                map.get(sort_str).add(str);
            }
            else{
                map.put(sort_str,new ArrayList<>());
                map.get(sort_str).add(str);
            }
          
        }
        List<List<String>> result = new ArrayList<>();
        for(List<String> values : map.values()){
            result.add(values);
        }
        return result;
    }
}
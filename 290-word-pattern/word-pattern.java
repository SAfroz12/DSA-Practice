import java.util.*;

class Solution {
    public boolean wordPattern(String pattern, String s) {
     String[] arr=s.split(" ");
if(pattern.length()!=arr.length) return false;
     Map<Character,String>map1=new HashMap<>();
     Map<String,Character>map2=new HashMap<>();
     for(int i=0;i<pattern.length();i++){
       char ch=pattern.charAt(i);
        map1.put(ch,arr[i]);
        map2.put(arr[i],ch);
     }        
     for(int i=0;i<arr.length;i++){
        char ch=pattern.charAt(i);

        if(!map1.get(ch).equals(arr[i]) || !map2.get(arr[i]).equals(ch)){
            return false;

        }
     }
     return true;

    }
}
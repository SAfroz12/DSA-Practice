
import java.util.*;

class Solution {
    public boolean isIsomorphic(String s, String t) {
          if(s.length()!=t.length())return false;
     //e-a,g-d,
     //a-e,d-g;
    Map<Character,Character>map1=new HashMap<>();
    Map<Character,Character>map2=new HashMap<>();
    for(int i=0;i<s.length();i++){
        char s1=s.charAt(i);
        char t1=t.charAt(i);

    map1.put(s1,t1);
    map2.put(t1,s1);


    };
    for(int i=0;i<t.length();i++){
 
   char s1=s.charAt(i);
        char t1=t.charAt(i);


        if(map1.get(s1)!=t1 || map2.get(t1)!=s1){
            return false;
        }
    }          
    return true;
    }
}
import java.util.*;

class Solution {
    public List<String> commonChars(String[] words) {
      int[] arr=new int[26];
      for(int i=0;i<words[0].length();i++){
        char ch=words[0].charAt(i);
        arr[ch-'a']++;

      }
      for(int i=0;i<words.length;i++){
        int[] arr1=new int[26];
        for(int j=0;j<words[i].length();j++){
            char ch=words[i].charAt(j);
            arr1[ch-'a']++;
        } 

        for(int k=0;k<26;k++){
            arr[k]=Math.min(arr[k],arr1[k]);

        }

      }
List<String>list=new ArrayList<>();

for(int i=0;i<26;i++){
    while(arr[i]>0){
        char ch=(char)(i+'a');
     list.add(String.valueOf(ch));
     arr[i]--;

    }
    }
    return list;

    }
}
import java.util.*;

class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        Set<Integer>set=new HashSet<>();
        List<Integer>list2=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        };
        int j=0;
        while(j<nums.length){
           if(!set.contains(j+1)){
            list2.add(j+1);
           }
           j++;
        }

        
        return list2;
    }
}
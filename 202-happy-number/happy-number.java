import java.util.*;

class Solution {
    public boolean isHappy(int n) {
        Set<Integer> set = new HashSet<>();
        
        while (n!=1 && !set.contains(n)) {
set.add(n);
        int squaredOne = 0;
            while (n > 0) {
          int digit=n%10;
           squaredOne+=digit*digit;
           n=n/10;

            }
       
            n=squaredOne;


        }
        return n==1;
    }
}
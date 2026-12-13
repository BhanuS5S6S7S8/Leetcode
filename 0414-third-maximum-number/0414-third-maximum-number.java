class Solution {
    public int thirdMax(int[] nums) {
        long max1 = Long.MIN_VALUE ;
        for(int i : nums){
            if(max1 < i){
                max1= i  ; 
            }
        }

        long max2 = Long.MIN_VALUE ;
        for(int i : nums){
            if(max2 < i && i != max1){
                max2 = i ; 
            }
        }
        long max3 = Long.MIN_VALUE ;
        for(int i : nums){
            if(max3 < i && i != max1 && i != max2){
                max3 = i ; 
            }
        }
        if(max3 == Long.MIN_VALUE){
            if(max1 == Long.MIN_VALUE){
                return 0 ;
            }
            return (int)max1 ; 
        }
        return (int)max3 ; 
    }
}
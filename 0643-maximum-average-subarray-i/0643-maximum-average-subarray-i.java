class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int max = Integer.MIN_VALUE  ; 
        int sum = 0 ; 
        int left = 0 ; 
        int right = k ; 
        for(int i = 0 ; i < k ; i++){
            sum += nums[i] ; 
        }
        max = Math.max(max , sum ) ; 
        while(right < nums.length){
            sum -= nums[left] ;     
            left++ ; 
            sum += nums[right] ;
            right++ ; 
            max = Math.max(max , sum ) ; 
        }
        double ans = (double) max/k ; 
        return ans ;  
    }
}
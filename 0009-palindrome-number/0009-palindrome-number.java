class Solution {
    public boolean isPalindrome(int x) {
        int ans = 0 ; 
        int n = x ;
        while(n > 0){
            ans = ans * 10 ; 
            ans += n%10 ;
            n = n/10 ; 
        }
        return ans == x ; 
    }
}
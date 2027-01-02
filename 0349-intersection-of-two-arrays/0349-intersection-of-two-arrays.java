class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int[] ans = new int[nums1.length] ; 
        int k = 0 ; 
        HashSet<Integer> hs1 = new HashSet<>() ; 
        HashSet<Integer> hs2 = new HashSet<>() ; 
        for(int i = 0 ; i < nums1.length ; i++){
            hs1.add(nums1[i]) ; 
        }
        for(int i = 0 ; i < nums2.length ; i++){
            hs2.add(nums2[i]) ; 
        }
        for(int num : hs1){
            if(hs2.contains(num)){
                ans[k] = num ;
                k++ ;  
            } 
        }
        return Arrays.copyOf(ans , k) ; 
    }
}
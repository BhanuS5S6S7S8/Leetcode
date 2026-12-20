class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length())
            return false;
        HashMap<Character,Integer> hm1 = new HashMap<>() ;
        char[] ch1 = s1.toCharArray() ; 
        for(int i = 0 ; i < ch1.length ; i++ ){
            hm1.put(ch1[i] , hm1.getOrDefault(ch1[i] , 0 ) +1 ) ; 
        }
        HashMap<Character,Integer> hm2 = new HashMap<>() ; 
        char[] ch2 = s2.toCharArray() ; 
        int left = 0 ; 
        int right = ch1.length ; 
        for(int i = 0 ; i< right ; i++){
            hm2.put(ch2[i] , hm2.getOrDefault(ch2[i] , 0 ) + 1 ) ; 
        }
        if(hm1.equals(hm2)){
            return true ;
        }while(right < ch2.length){
            hm2.put(ch2[left] , hm2.get(ch2[left]) -1 ) ;
            if(hm2.get(ch2[left]) == 0){
                hm2.remove(ch2[left]) ; 
            }
            left++ ; 
            hm2.put(ch2[right] , hm2.getOrDefault(ch2[right] , 0 ) + 1 ) ; 
            right++ ; 
            if(hm1.equals(hm2)){
                return true ; 
            }
        }
        return false ; 


    }
}
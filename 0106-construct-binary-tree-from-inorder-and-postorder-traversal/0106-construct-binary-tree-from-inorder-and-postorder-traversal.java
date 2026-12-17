class Solution {
    HashMap<Integer,Integer> hm ;
    int idx ;
    public TreeNode build(int[] inorder , int[] postorder , int low , int high){
        if(low > high){
            return null ;
        }

        int val = postorder[idx--] ; 
        TreeNode root = new TreeNode(val) ; 
        int mid = hm.get(val) ; 

        root.right = build(inorder , postorder , mid+1 , high ) ; 
        root.left = build(inorder , postorder , low , mid-1 ) ;

        return root ; 
    }
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        hm = new HashMap<>() ; 
        for(int i = 0 ; i < inorder.length ; i++){
            hm.put(inorder[i] , i) ;
        }
        idx = inorder.length-1 ; 
        return build(inorder , postorder , 0 , inorder.length -1 ) ;
    }
}
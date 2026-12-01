class Solution {
    int diametre=0;
    public int diameterOfBinaryTree(TreeNode root) {
        height(root);
        return diametre;
        
    }
    int height(TreeNode root){
        if(root==null){
            return 0;
        }
        int left=height(root.left);
        int right=height(root.right);
        diametre=Math.max(diametre,left+right);
        return Math.max(left,right)+1;
    }
}
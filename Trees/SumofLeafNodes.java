public class SumofLeafNodes {
    public static int sumOfLeafNodes(TreeNode root) {
        if(root==null) {
            return 0;
        }
        if(root.left==null && root.right==null) {
            return root.val;
        }
        return (sumOfLeafNodes(root.left)+sumOfLeafNodes(root.right));
        
    }
    
}

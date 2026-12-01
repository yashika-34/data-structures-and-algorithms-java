public class maxElement {
    public static int maxElementIntree(TreeNode root) {
		if(root==null) {
			return -1;
		}
		int left=maxElementIntree(root.left);
		int right=maxElementIntree(root.right);
		return Math.max(root.val, Math.max(left, right));
		
	}
    
}

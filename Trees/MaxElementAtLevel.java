public class MaxElementAtLevel {
	public static int MaxElement(TreeNode root, int level) {
		if(root==null) {
			return Integer.MIN_VALUE;
		}
		
		if(level==1) {
			return root.val;
		}
		int left=MaxElement(root.left,level-1);
		int right=MaxElement(root.right,level-1);
		return Math.max(left, right);
	}

}
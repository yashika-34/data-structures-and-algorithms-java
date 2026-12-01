public class MinElementAtLevel {
	static int minElement(TreeNode root,int level) {
		if(root==null) {
			return Integer.MAX_VALUE;
		}
		if(level==1) {
			return root.val;
		}
		int left=minElement(root.left,level-1);
		int right=minElement(root.right,level-1);
		return Math.min(left, right);
	}

}


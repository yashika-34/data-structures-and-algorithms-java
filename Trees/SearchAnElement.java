public class SearchAnElement {
    public static boolean SearchElement(TreeNode root, int key) {
		if(root==null) {
			return false;
		}
		if(root.val==key) {
			return true;
		}
		return ((SearchElement(root.left,key)) || (SearchElement(root.right,key)));
	}
    
}

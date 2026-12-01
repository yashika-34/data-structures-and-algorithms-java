# 🌳 Binary Trees, BST & Graphs DSA in Java

This folder contains implementations and problem solutions on **Binary Trees, Binary Search Trees (BST), N-ary Trees, and Graph Traversals** using Java.

---

## 📌 Core Concepts

A **Binary Tree** is a hierarchical data structure where each node has at most two children, referred to as the `left` child and the `right` child.

### Node Structure
```java
public class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
        this.left = null;
        this.right = null;
    }
}
```

---

## 📚 Topics Covered

- **Tree Traversals (DFS & BFS):**
  - **Inorder (`Left -> Root -> Right`):** Produces sorted order for Binary Search Trees (`InorderTraversal.java`, `Main.java`).
  - **Preorder (`Root -> Left -> Right`):** Recursive N-ary and iterative stack-based preorder (`NaryTreePreorder.java`, `IterativePreorder.java`).
  - **Postorder (`Left -> Right -> Root`):** Useful for bottom-up deletion and subtree evaluations (`PostorderTraversal.java`).
  - **Level Order (BFS):** Queue-based breadth-first traversal (`NaryTreeLevelOrder.java`).
- **Tree Metrics & Structure Checks:** Node counts, leaf node counts, maximum depth, LCA, maximum path sum, diameter, balance, symmetry, and equality checks.
- **Binary Search Trees (BST):** Search, delete node, $K$-th smallest element, and BST reordering combinatorics.
- **Graph Traversals (DFS):** Connected components on grids and adjacency matrices (`NumberOfIslands.java`, `NumberOfProvinces.java`).

---

## 📂 Files & Problem Solutions (30 Files: 18 Implemented, 12 Placeholders)

### ✅ Implemented Solutions (18)

| File | Problem / Concept | LeetCode / Source | Time Complexity | Space Complexity |
|---|---|---|:---:|:---:|
| [`TreeNode.java`](TreeNode.java) | Binary Tree Node definition | Core DSA | - | - |
| [`Main.java`](Main.java) | Tree construction & Inorder Traversal driver | Core DSA | $O(N)$ | $O(H)$ |
| [`InorderTraversal.java`](InorderTraversal.java) | Binary Tree Inorder Traversal | LeetCode 94 | $O(N)$ | $O(H)$ |
| [`PostorderTraversal.java`](PostorderTraversal.java) | Binary Tree Postorder Traversal | LeetCode 145 | $O(N)$ | $O(H)$ |
| [`IterativePreorder.java`](IterativePreorder.java) | Iterative N-ary Tree Preorder Traversal (Stack) | Core DSA / LC 589 | $O(N)$ | $O(N)$ |
| [`MaximumDepthOfTree.java`](MaximumDepthOfTree.java) | Maximum Depth of Binary Tree | LeetCode 104 | $O(N)$ | $O(H)$ |
| [`MaxPathSum.java`](MaxPathSum.java) | Binary Tree Maximum Path Sum | LeetCode 124 | $O(N)$ | $O(H)$ |
| [`LowestCommonAncestor.java`](LowestCommonAncestor.java) | Lowest Common Ancestor (LCA) | LeetCode 236 | $O(N)$ | $O(H)$ |
| [`TotalNumberNodes.java`](TotalNumberNodes.java) | Count Total Nodes in a Binary Tree | Core DSA | $O(N)$ | $O(H)$ |
| [`NumberofLeafNodes.java`](NumberofLeafNodes.java) | Count Leaf Nodes in a Binary Tree | Core DSA | $O(N)$ | $O(H)$ |
| [`KthSmallestBST.java`](KthSmallestBST.java) | Kth Smallest Element in a BST | LeetCode 230 | $O(H + K)$ | $O(H)$ |
| [`DeleteNodeBST.java`](DeleteNodeBST.java) | Delete Node in a BST | LeetCode 450 | $O(H)$ | $O(H)$ |
| [`SearchBST.java`](SearchBST.java) | Search in a Binary Search Tree | LeetCode 700 | $O(H)$ | $O(1)$ |
| [`NaryTreePreorder.java`](NaryTreePreorder.java) | N-ary Tree Preorder Traversal | LeetCode 589 | $O(N)$ | $O(N)$ |
| [`NaryTreeLevelOrder.java`](NaryTreeLevelOrder.java) | N-ary Tree Level Order Traversal | LeetCode 429 | $O(N)$ | $O(N)$ |
| [`NumberOfIslands.java`](NumberOfIslands.java) | Number of Islands (Grid DFS) | LeetCode 200 | $O(M \cdot N)$ | $O(M \cdot N)$ |
| [`NumberOfProvinces.java`](NumberOfProvinces.java) | Number of Provinces (Graph DFS) | LeetCode 547 | $O(N^2)$ | $O(N)$ |
| [`NumWaysSameBST.java`](NumWaysSameBST.java) | Number of Ways to Reorder Array to Get Same BST | LeetCode 1569 | $O(N^2)$ | $O(N^2)$ |

### 📝 Planned / Placeholder Files (12)

> These `.java` files have been created in the directory and are currently empty stubs awaiting implementation:

| File | Intended Problem / Concept | LeetCode / Source | Status |
|---|---|---|:---:|
| [`BalancedBinaryTree.java`](BalancedBinaryTree.java) | Balanced Binary Tree | LeetCode 110 | Placeholder |
| [`DiametreOFBinaryTree.java`](DiametreOFBinaryTree.java) | Diameter of Binary Tree | LeetCode 543 | Placeholder |
| [`InvertTree.java`](InvertTree.java) | Invert Binary Tree | LeetCode 226 | Placeholder |
| [`iterativeInorder.java`](iterativeInorder.java) | Iterative Binary Tree Inorder Traversal | LeetCode 94 | Placeholder |
| [`iterativePostorder.java`](iterativePostorder.java) | Iterative Binary Tree Postorder Traversal | LeetCode 145 | Placeholder |
| [`SameTree.java`](SameTree.java) | Same Tree | LeetCode 100 | Placeholder |
| [`SymmetricTree.java`](SymmetricTree.java) | Symmetric Tree | LeetCode 101 | Placeholder |
| [`SearchAnElement.java`](SearchAnElement.java) | Search an Element in a Binary Tree | Core DSA | Placeholder |
| [`maxElement.java`](maxElement.java) | Maximum Element in a Binary Tree | Core DSA | Placeholder |
| [`MaxElementAtLevel.java`](MaxElementAtLevel.java) | Maximum Element at Each Level | Core DSA / LC 515 | Placeholder |
| [`MinElementAtLevel.java`](MinElementAtLevel.java) | Minimum Element at Each Level | Core DSA | Placeholder |
| [`SumofLeafNodes.java`](SumofLeafNodes.java) | Sum of Leaf Nodes | Core DSA | Placeholder |

*(Where $N$ is the number of nodes and $H$ is the tree height: $O(\log N)$ for balanced trees, $O(N)$ for skewed trees).*

---

## ⏱️ Key Complexity Insights

| Algorithm | Best / Average Time | Worst Case Time | Auxiliary Space |
|---|:---:|:---:|:---:|
| **Tree Traversals (DFS)** | $O(N)$ | $O(N)$ | $O(H)$ call stack |
| **Level Order Traversal (BFS)** | $O(N)$ | $O(N)$ | $O(W)$ queue width |
| **Height / Max Depth** | $O(N)$ | $O(N)$ | $O(H)$ call stack |
| **Lowest Common Ancestor** | $O(N)$ | $O(N)$ | $O(H)$ call stack |
| **BST Search / Insert / Delete** | $O(\log N)$ | $O(N)$ | $O(1)$–$O(H)$ |

---

## ▶️ How to Run

Compile and run packaged tree files from the repository root:

```bash
# Compile
javac Trees/Main.java

# Run
java Trees.Main
```

---

**Author:** Yashika Garg

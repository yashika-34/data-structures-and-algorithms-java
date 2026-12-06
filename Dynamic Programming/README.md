# 🧠 Dynamic Programming DSA in Java

This folder contains implementations and practice problems on **Dynamic Programming (Memoization & Tabulation)** using Java.

---

## 📌 Core Concepts

- **Top-Down (Memoization):** Solve recursively while caching subproblem results in a `dp[]` array to avoid redundant recomputation (`MinEneryjump.java`).
- **Bottom-Up (Tabulation):** Iteratively fill a `dp[]` table from base cases up to the target state (`nthFibonacci.java`).
- **State Transition:** Break a problem into overlapping subproblems (e.g., 1-step or 2-step jumps/stairs in `CountWays.java`).

---

## 📂 Files & Problem Solutions (3 Solutions)

| File | Problem / Concept | LeetCode / Source | Time Complexity | Space Complexity |
|---|---|---|:---:|:---:|
| [`CountWays.java`](CountWays.java) | Climbing Stairs / Count Ways to Reach Nth Stair | LeetCode 70 / GfG | $O(2^N)$ recursive | $O(N)$ call stack |
| [`MinEneryjump.java`](MinEneryjump.java) | Frog Jump / Minimum Energy Jump (Memoization) | GfG Classic | $O(N)$ | $O(N)$ |
| [`nthFibonacci.java`](nthFibonacci.java) | N-th Fibonacci Number (Bottom-up Tabulation) | LeetCode 509 / GfG | $O(N)$ | $O(N)$ |

---

**Author:** Yashika Garg

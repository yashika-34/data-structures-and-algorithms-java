-- LeetCode 586: Customer Placing the Largest Number of Orders
-- URL: https://leetcode.com/problems/customer-placing-the-largest-number-of-orders/
-- Difficulty: Easy

SELECT customer_number
FROM Orders
GROUP BY customer_number
ORDER BY COUNT(*) DESC
LIMIT 1;

-- LeetCode 183: Customers Who Never Order
-- URL: https://leetcode.com/problems/customers-who-never-order/
-- Difficulty: Easy

SELECT c.name AS Customers
FROM Customers c
LEFT JOIN Orders o
ON c.id = o.customerId
WHERE o.id IS NULL;

-- LeetCode 181: Employees Earning More Than Their Managers
-- URL: https://leetcode.com/problems/employees-earning-more-than-their-managers/
-- Difficulty: Easy

SELECT e.name AS Employee
FROM Employee e
JOIN Employee m
ON e.managerId = m.id
WHERE e.salary > m.salary;

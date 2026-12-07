-- LeetCode 176: Second Highest Salary
-- URL: https://leetcode.com/problems/second-highest-salary/
-- Difficulty: Medium

SELECT MAX(salary) AS SecondHighestSalary
FROM Employee
WHERE salary < (SELECT MAX(salary) FROM Employee);

-- LeetCode 175: Combine Two Tables
-- URL: https://leetcode.com/problems/combine-two-tables/
-- Difficulty: Easy

SELECT p.firstName, p.lastName, a.city, a.state
FROM Person p
LEFT JOIN Address a
ON p.personId = a.personId;

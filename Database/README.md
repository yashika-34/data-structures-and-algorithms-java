# 🗄️ Database (SQL) Solutions

This folder contains SQL query solutions for **LeetCode Database** problems using MySQL.

---

## 📌 Core Concepts Covered

- **Joins:** `LEFT JOIN`, self-joins (`EmployeesEarningMoreThanManagers.sql`, `ConsecutiveNumbers.sql`, `DeleteDuplicateEmails.sql`).
- **Aggregation & Grouping:** `GROUP BY`, `HAVING`, `COUNT()`, `MAX()`, `ORDER BY ... LIMIT`.
- **Null Filtering:** Identifying unmatched records using `LEFT JOIN` + `IS NULL` (`CustomersWhoNeverOrder.sql`, `CustomerVisitedNoTransactions.sql`).
- **Subqueries:** Nested aggregations for ranking/max comparisons (`SecondHighestSalary.sql`).

---

## 📂 Problem Index (9 Solutions)

| File | Problem Description | LeetCode | Key SQL Concepts |
|---|---|:---:|:---|
| [`CombineTwoTables.sql`](CombineTwoTables.sql) | Combine Two Tables | LeetCode 175 | `LEFT JOIN` |
| [`SecondHighestSalary.sql`](SecondHighestSalary.sql) | Second Highest Salary | LeetCode 176 | Subquery + `MAX()` |
| [`ConsecutiveNumbers.sql`](ConsecutiveNumbers.sql) | Consecutive Numbers | LeetCode 180 | Triple Self-Join + `DISTINCT` |
| [`EmployeesEarningMoreThanManagers.sql`](EmployeesEarningMoreThanManagers.sql) | Employees Earning More Than Their Managers | LeetCode 181 | Self-Join |
| [`DuplicateEmails.sql`](DuplicateEmails.sql) | Duplicate Emails | LeetCode 182 | `GROUP BY` + `HAVING` |
| [`CustomersWhoNeverOrder.sql`](CustomersWhoNeverOrder.sql) | Customers Who Never Order | LeetCode 183 | `LEFT JOIN` + `IS NULL` |
| [`DeleteDuplicateEmails.sql`](DeleteDuplicateEmails.sql) | Delete Duplicate Emails | LeetCode 196 | Self-Join `DELETE` |
| [`CustomerLargestOrders.sql`](CustomerLargestOrders.sql) | Customer Placing the Largest Number of Orders | LeetCode 586 | `GROUP BY` + `ORDER BY COUNT(*) DESC LIMIT 1` |
| [`CustomerVisitedNoTransactions.sql`](CustomerVisitedNoTransactions.sql) | Customer Who Visited but Did Not Make Any Transactions | LeetCode 1581 | `LEFT JOIN` + `IS NULL` + `GROUP BY` |

---

**Author:** Yashika Garg

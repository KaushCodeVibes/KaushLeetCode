# Write your MySQL query statement below
SELECT DISTINCT l1.num as ConsecutiveNums
From Logs as l1
Join Logs as l2 on l1.id+1=l2.id
Join Logs as l3 on l2.id+1=l3.id
WHERE
l1.num=l2.num AND l2.num=l3.num;


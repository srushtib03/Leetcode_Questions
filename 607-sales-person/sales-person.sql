# Write your MySQL query statement below
SELECT s.name
FROM SalesPerson s
WHERE s.name not in
    (SELECT s.name 
    FROM SalesPerson s
    JOIN Orders o on s.sales_id=o.sales_id
     JOIN Company c on o.com_id= c.com_id
    WHERE c.name='Red')
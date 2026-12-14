# Write your MySQL query statement below

select c.name as customers
from customers as c
left join orders as o
on c.id = o.customerId
where o.customerId is null;

-- select name as Customers
-- from customers 
-- where id not in (
--     select customerId from orders)
# Write your MySQL query statement below
with EmployeeSalaryRank as(select *,
Dense_Rank() over(partition by departmentId order by salary DESC) as salaryRank
from Employee)
select 
d.name as Department,
e.name as Employee,
e.salary
from EmployeeSalaryRank e Inner join Department d on e.departmentId =d.id where 
e.salaryRank<=3;

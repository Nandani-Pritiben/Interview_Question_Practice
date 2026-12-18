 with HighestRank AS (
 Select 
 name,
 id,
 departmentId,
 salary,
 Dense_Rank() over(partition by departmentId order by salary DESC) As SalaryRank
from Employee order by id ASC)
Select 
d.name as Department,
s.name as Employee,
s.salary as Salary
 from HighestRank s left join Department d
on s.departmentId=d.id
where s.SalaryRank=1;

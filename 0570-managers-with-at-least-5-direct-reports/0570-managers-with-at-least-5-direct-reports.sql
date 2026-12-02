# Write your MySQL query statement below
select m.name from employee as e inner join  employee as m on e.managerId=m.id  group by e.managerId,m.name having count(*)>=5;
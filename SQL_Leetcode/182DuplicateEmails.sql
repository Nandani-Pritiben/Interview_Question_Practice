Select email as Email from (
    select email,Count(*) from Person group by email having Count(*)>1
)t;

create or replace function total_marks(
    mark1 int,
    mark2 int,
    mark3 int
)
returns int as $$
begin
    return mark1 + mark2 + mark3;
end;
$$ language plpgsql;

create or replace procedure student_result(
    mark1 int,
    mark2 int,
    mark3 int
)
language plpgsql
as $$
declare
    total int;
begin
    total := total_marks(mark1, mark2, mark3);
    raise notice 'total marks : %', total;
    if total >= 150 then
        raise notice 'result : pass';
    else
        raise notice 'result : fail';
    end if;
end;
$$;

call student_result(60,50,70);






create or replace function simple_interest(
    p numeric,
    r numeric,
    t numeric
)
returns numeric as $$
begin
    return (p * r * t) / 100;
end;
$$ language plpgsql;

create or replace procedure interest_details(
    p numeric,
    r numeric,
    t numeric
)
language plpgsql
as $$
declare
    si numeric;
    total numeric;
begin
    si := simple_interest(p, r, t);
    total := p + si;

    raise notice 'principal amount : %', p;
    raise notice 'simple interest : %', si;
    raise notice 'total amount : %', total;
end;
$$;


call interest_details(10000,5,2);
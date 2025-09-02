CREATE TABLE if  not exists employee (
  id integer,
  first_name varchar(50),
  last_name varchar(50),
  age integer,
  designation varchar(250),
  phone_number varchar(15),
  join_date date,
  address varchar(500),
  date_of_birth date,
  created_at timestamp,
  updated_at timestamp,
  primary key (id)
);
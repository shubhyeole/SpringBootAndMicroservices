create table if not exists courses(
course_id int AUTO_INCREMENT primary key,
course_name varchar(30),
description varchar(80),
price int,
category_id int not null,
foreign key(category_id) references categories(id)
ON DELETE CASCADE
ON UPDATE CASCADE
);
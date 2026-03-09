create table usuarios(
                         id bigint not null auto_increment,
                         login varchar(100) not null,
                         clave varchar(300) not null,

                         primary key(id)
);

insert into usuarios (id, login, clave) values (1, 'alexis.pro', '$2a$10$Y50UaMFOxteibQEYfDj61OJ4shg9.S.V7YvV7xXG0JvLzG5L1V2iG');


create table users
(
    id       bigserial
        primary key,
    name     varchar(255) not null,
    email    varchar(255) not null,
    password varchar(255) not null
);

alter table users
    owner to postgres;

create table addresses
(
    id      bigserial
        primary key,
    street  varchar(255) not null,
    city    varchar(255) not null,
    zip     varchar(255) not null,
    user_id bigint       not null
        references users
);

alter table addresses
    owner to postgres;


drop table if exists beer;

drop table if exists customer;

create table beer
(
    id               UUID PRIMARY KEY,
    beer_name        varchar(50)    not null,
    beer_style       smallint       not null,
    created_date     timestamp(6),
    price            decimal(38, 2) not null,
    quantity_on_hand integer,
    upc              varchar(255)   not null,
    updated_date     timestamp(6),
    version          integer        NOT NULL DEFAULT 0
);

create table customer
(
    id                 UUID PRIMARY KEY,
    created_date       timestamp(6),
    customer_name      varchar(255),
    last_modified_date timestamp(6),
    version            integer NOT NULL DEFAULT 0
);
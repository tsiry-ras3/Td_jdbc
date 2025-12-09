\c product_management_db

Create table
    Product (
        id int primary key,
        name varchar(255),
        price numeric,
        creation_datetime timestamp
    );

Create table
    Product_category (
        id int primary key,
        name varchar(255),
        product_id int not null,
        Constraint fk_product Foreign key (product_id) References product (id) on delete cascade on update cascade
    );
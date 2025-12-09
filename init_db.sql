
Create database product_management_db;

Create user product_manager_user with password '123456';


\c product_management_db;

-- grant all privileges on schema public to product_manager_user;
-- grant all privileges on all tables in schema public to product_manager_user;

alter default privileges in schema public 
grant all privileges on tables to product_manager_user;
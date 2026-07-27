insert into category (id, name, description)
values
    (1, 'Electronics', 'Devices and accessories for everyday use'),
    (2, 'Books', 'Printed and digital reading materials'),
    (3, 'Home', 'Products for home and kitchen use');

insert into product (id, name, description, availability_quantity, price, category_id)
values
    (1, 'Laptop', 'Portable computer for work and study', 15, 999.99, 1),
    (2, 'Wireless Mouse', 'Ergonomic mouse with Bluetooth connectivity', 40, 29.99, 1),
    (3, 'Mechanical Keyboard', 'RGB backlit mechanical keyboard', 25, 79.99, 1),
    (4, 'Spring Boot in Action', 'Practical guide to building Spring applications', 30, 39.99, 2),
    (5, 'Cookware Set', 'Non-stick cookware set for daily cooking', 20, 89.99, 3),
    (6, 'Vacuum Cleaner', 'Compact vacuum cleaner for home cleaning', 12, 149.99, 3);

select setval('category_seq', (select coalesce(max(id), 1) from category), true);
select setval('product_seq', (select coalesce(max(id), 1) from product), true);
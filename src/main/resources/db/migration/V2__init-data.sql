INSERT INTO public.beer (id, beer_name, beer_style, created_date, price, quantity_on_hand, upc, updated_date, "version")
VALUES ('3f9f5eec-b0b7-4aa2-be10-b92fac0b436c', 'Galaxy Cat', 8, '2026-07-06 12:39:01.434', 12.99, 122, '123456',
        '2026-07-06 12:39:01.434', 0),
       ('71020b9d-7891-426f-a968-67fb7102ea33', 'Crank', 5, '2026-07-06 12:39:01.456', 12.99, 122, '123456',
        '2026-07-06 12:39:01.456', 0),
       ('8d56b8da-d6cf-46f3-8762-3b885da79937', 'Lech', 7, '2026-07-06 12:39:01.460', 12.99, 122, '123456',
        '2026-07-06 12:39:01.460', 0);

INSERT INTO public.customer (id, created_date, customer_name, last_modified_date, "version")
VALUES ('332ad3a2-eec4-412c-b49c-31a057e1b02d', '2026-07-06 12:39:01.468', 'Customer1', '2026-07-06 12:39:01.468', 0),
       ('946b8a8c-675e-42db-af47-b183e7fc9521', '2026-07-06 12:39:01.472', 'customer2', '2026-07-06 12:39:01.472', 0),
       ('d53625ff-96e1-4aac-9026-878cf615420b', '2026-07-06 12:39:01.476', 'customer3', '2026-07-06 12:39:01.476', 0);

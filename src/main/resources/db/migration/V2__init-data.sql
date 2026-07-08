INSERT INTO public.beer (id, beer_name, beer_style, created_date, price, quantity_on_hand, upc, updated_date)
VALUES ('3f9f5eec-b0b7-4aa2-be10-b92fac0b436c', 'Galaxy Cat', 8, CURRENT_TIMESTAMP, 12.99, 122, '123456',CURRENT_TIMESTAMP),
       ('71020b9d-7891-426f-a968-67fb7102ea33', 'Crank', 5, CURRENT_TIMESTAMP, 12.99, 122, '123456', CURRENT_TIMESTAMP),
       ('8d56b8da-d6cf-46f3-8762-3b885da79937', 'Lech', 7, CURRENT_TIMESTAMP, 12.99, 122, '123456', CURRENT_TIMESTAMP);

INSERT INTO public.customer (id, created_date, customer_name, last_modified_date)
VALUES ('332ad3a2-eec4-412c-b49c-31a057e1b02d', CURRENT_TIMESTAMP, 'Customer1', CURRENT_TIMESTAMP),
       ('946b8a8c-675e-42db-af47-b183e7fc9521', CURRENT_TIMESTAMP, 'customer2', CURRENT_TIMESTAMP),
       ('d53625ff-96e1-4aac-9026-878cf615420b', CURRENT_TIMESTAMP, 'customer3', CURRENT_TIMESTAMP);

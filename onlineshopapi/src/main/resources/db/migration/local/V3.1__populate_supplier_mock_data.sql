INSERT INTO suppliers (id, name, contact_email, contact_phone)
VALUES ('feed0001-0000-0000-0000-000000000001', 'TechSource Ltd',       'contact@techsource.com',   '+40 21 000 0001'),
       ('feed0002-0000-0000-0000-000000000002', 'Fashion Depot',        'hello@fashiondepot.com',   '+40 21 000 0002'),
       ('feed0003-0000-0000-0000-000000000003', 'HomeGoods Supply Co',  'info@homegoodssupply.com', '+40 21 000 0003'),
       ('feed0004-0000-0000-0000-000000000004', 'ActiveLife Wholesale', 'sales@activelife.com',     '+40 21 000 0004');

-- Electronics → TechSource Ltd
UPDATE products SET supplier_id = 'feed0001-0000-0000-0000-000000000001'
WHERE id IN (
    'fade0001-0000-0000-0000-000000000001',
    'fade0002-0000-0000-0000-000000000002',
    'fade0003-0000-0000-0000-000000000003'
);

-- Clothing → Fashion Depot
UPDATE products SET supplier_id = 'feed0002-0000-0000-0000-000000000002'
WHERE id IN (
    'fade0004-0000-0000-0000-000000000004',
    'fade0005-0000-0000-0000-000000000005'
);

-- Home & Garden → HomeGoods Supply Co
UPDATE products SET supplier_id = 'feed0003-0000-0000-0000-000000000003'
WHERE id IN (
    'fade0006-0000-0000-0000-000000000006',
    'fade0007-0000-0000-0000-000000000007'
);

-- Sports → ActiveLife Wholesale
UPDATE products SET supplier_id = 'feed0004-0000-0000-0000-000000000004'
WHERE id IN (
    'fade0008-0000-0000-0000-000000000008',
    'fade0009-0000-0000-0000-000000000009',
    'fade000a-0000-0000-0000-00000000000a'
);

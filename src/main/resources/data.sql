INSERT INTO shipments (
    id,
    tracking_number,
    customer_name,
    origin,
    destination,
    shipment_date,
    currency,
    status
) VALUES
      (1, 'SHP-001', 'Acme Corporation', 'Porto', 'Madrid', '2026-01-10', 'EUR', 'DELIVERED'),
      (2, 'SHP-002', 'Global Retail Ltd', 'Lisbon', 'Paris', '2026-01-12', 'EUR', 'DELIVERED'),
      (3, 'SHP-003', 'Ocean Trade SA', 'Valencia', 'Porto', '2026-01-15', 'EUR', 'IN_TRANSIT'),
      (4, 'SHP-004', 'Northern Foods GmbH', 'Hamburg', 'Porto', '2026-01-18', 'EUR', 'DELIVERED');

INSERT INTO income_types (
    id,
    name
) VALUES
      (1, 'Customer Freight Payment'),
      (2, 'Additional Handling Fee'),
      (3, 'Insurance Fee'),
      (4, 'Express Delivery Fee');

INSERT INTO cost_types (
    id,
    name
) VALUES
      (1, 'Carrier Cost'),
      (2, 'Fuel Cost'),
      (3, 'Port Fee'),
      (4, 'Handling Cost'),
      (5, 'additional');

INSERT INTO shipment_incomes (
    id,
    shipment_id,
    income_type_id,
    description,
    amount,
    income_date
) VALUES
      (1, 1, 1, 'Main customer payment for shipment SHP-001', 1200.00, '2026-01-10'),
      (2, 1, 2, 'Additional handling service for fragile goods', 100.00, '2026-01-10'),

      (3, 2, 1, 'Main customer payment for shipment SHP-002', 900.00, '2026-01-12'),

      (4, 3, 1, 'Main customer payment for shipment SHP-003', 700.00, '2026-01-15'),
      (5, 3, 3, 'Shipment insurance fee', 50.00, '2026-01-15'),

      (6, 4, 1, 'Main customer payment for shipment SHP-004', 500.00, '2026-01-18');

INSERT INTO shipment_costs (
    id,
    shipment_id,
    cost_type_id,
    description,
    amount,
    cost_date
) VALUES
      (1, 1, 1, 'External carrier service', 700.00, '2026-01-10'),
      (2, 1, 2, 'Fuel surcharge', 120.00, '2026-01-10'),
      (3, 1, 3, 'Port fee', 80.00, '2026-01-10'),

      (4, 2, 1, 'Carrier service', 950.00, '2026-01-12'),

      (5, 3, 1, 'Carrier service', 400.00, '2026-01-15'),
      (6, 3, 4, 'Warehouse handling', 90.00, '2026-01-15'),

      (7, 4, 1, 'Carrier service', 350.00, '2026-01-18'),
      (8, 4, 2, 'Fuel cost', 100.00, '2026-01-18'),
      (9, 4, 4, 'Handling cost', 50.00, '2026-01-18');

ALTER TABLE shipments ALTER COLUMN id RESTART WITH 5;
ALTER TABLE income_types ALTER COLUMN id RESTART WITH 5;
ALTER TABLE cost_types ALTER COLUMN id RESTART WITH 5;
ALTER TABLE shipment_incomes ALTER COLUMN id RESTART WITH 7;
ALTER TABLE shipment_costs ALTER COLUMN id RESTART WITH 10;
ALTER TABLE shipment_profit_calculations ALTER COLUMN id RESTART WITH 1;
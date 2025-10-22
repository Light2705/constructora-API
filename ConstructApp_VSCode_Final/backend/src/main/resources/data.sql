
INSERT INTO suppliers(id, name, contact) VALUES (1,'Proveedor ABC','contacto@abc.com');
INSERT INTO suppliers(id, name, contact) VALUES (2,'Distribuciones XYZ','ventas@xyz.com');

INSERT INTO materials(id, name, description, price, quantity, supplier_id) VALUES
(1,'Cemento','Saco 50kg',25.50,100,1),
(2,'Arena','M3 de arena',10.00,50,2);

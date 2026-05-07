INSERT INTO venta (
    producto, 
    cantidad, 
    fecha_venta, 
    hora_venta, 
    monto_total, 
    descuento, 
    comentario, 
    monto_final, 
    nombre_cliente, 
    rut_cliente, 
    direccion_cliente, 
    metodo_pago
) VALUES
('Televisor LED 50 pulgadas', 1, '2024-05-01', '10:30:00', 450000.00, 50000.00, 'Cliente frecuente', 400000.00, 'Juan Perez', '12345678-1', 'Av. Providencia 1234, Santiago', 'Tarjeta de Credito'),
('Audifonos Bluetooth', 2, '2024-05-01', '11:15:00', 60000.00, 0.00, NULL, 60000.00, 'Maria Gonzalez', '15987654-2', 'Calle Los Olivos 456, Vina del Mar', 'Debito'),
('Smartphone Galaxy S23', 1, '2024-05-02', '09:45:00', 850000.00, 85000.00, 'Promocion Cyber', 765000.00, 'Carlos Munoz', '18222333-4', 'Pje. Las Rosas 78, Concepcion', 'Transferencia'),
('Mouse Gamer RGB', 3, '2024-05-02', '14:20:00', 75000.00, 5000.00, 'Venta por pack', 70000.00, 'Ana Silva', '10555444-3', 'Condominio El Roble 12, La Serena', 'Efectivo'),
('Laptop Pro 14 pulgadas', 1, '2024-05-03', '16:05:00', 1200000.00, 100000.00, 'Garantia extendida incluida', 1100000.00, 'Roberto Diaz', '9876543-K', 'Arauco 990, Chillan', 'Tarjeta de Credito'),
('Teclado Mecanico', 1, '2024-05-03', '17:50:00', 45000.00, 0.00, NULL, 45000.00, 'Lucia Fernandez', '20111999-5', 'General Mackenna 432, Temuco', 'Debito'),
('Monitor Curvo 27 pulgadas', 2, '2024-05-04', '12:00:00', 400000.00, 20000.00, 'Descuento por segunda unidad', 380000.00, 'Pedro Soto', '14666777-8', 'San Martin 150, Antofagasta', 'Transferencia'),
('Camara Web 1080p', 1, '2024-05-04', '15:30:00', 35000.00, 0.00, 'Sin observaciones', 35000.00, 'Elena Rivas', '17444888-9', 'El Parron 044, San Bernardo', 'Efectivo'),
('Silla Ergonomica', 1, '2024-05-05', '10:10:00', 180000.00, 15000.00, 'Color negro', 165000.00, 'Jorge Castro', '11333222-7', 'Los Militares 5000, Las Condes', 'Tarjeta de Credito'),
('Disco Duro Externo 2TB', 1, '2024-05-05', '18:25:00', 65000.00, 0.00, NULL, 65000.00, 'Valeria Tapia', '16777111-6', 'Baquedano 123, Iquique', 'Debito'),
('Monitor Gamer', 1, '2024-05-10', '10:00:00', 200000.00, 0.00, 'Primera compra', 200000.00, 'Juan Perez', '12345678-1', 'Calle Falsa 123', 'Efectivo'),
('Teclado Mecanico', 1, '2024-05-15', '15:30:00', 50000.00, 5000.00, 'Segunda compra', 45000.00, 'Juan Perez', '12345678-1', 'Calle Falsa 123', 'Tarjeta de Credito'),
('Mouse Pad XL', 1, '2024-05-20', '11:20:00', 15000.00, 0.00, 'Tercera compra', 15000.00, 'Juan Perez', '12345678-1', 'Calle Falsa 123', 'Debito')
;
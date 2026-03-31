# Microservicio órdenes de compra para mascotas

## Endpoints
- GET `/ordenes`
- GET `/ordenes/{id}`
- GET `/ordenes/estado/{id}`
- GET `/ordenes/crear?cliente=...&mascota=...&producto=...&cantidad=...&montoTotal=...&fecha=...`
- GET `/ordenes/cancelar/{id}`
- GET `/ordenes/buscar-por-estado?estado=CREADA`

## Ejemplo crear orden
`http://localhost:8080/ordenes/crear?cliente=Pablo%20Fuentes&mascota=Perro&producto=Shampoo&cantidad=2&montoTotal=15980&fecha=2026-03-30`

# Microservicio reserva de citas médicas

## Endpoints
- GET `/citas`
- GET `/citas/{id}`
- GET `/citas/programar?paciente=...&especialidad=...&medico=...&fecha=...&hora=...`
- GET `/citas/cancelar/{id}`
- GET `/citas/disponibilidad?especialidad=...&fecha=...`

## Ejemplo programar cita
`http://localhost:8081/citas/programar?paciente=Pablo%20Fuentes&especialidad=Medicina%20General&medico=Dr.%20Lopez&fecha=2026-04-02&hora=15:00`

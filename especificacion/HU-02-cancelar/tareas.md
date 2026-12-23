# Tareas · HU-02 Cancelar una reserva

## Pruebas (`src/test/java/reservas/CancelarTest.java`)
- [x] Escribir prueba para CA-06 (cancelación válida, incluyendo exactamente 1 hora antes, laboratorio libre y límite liberado).
- [x] Escribir prueba para CA-07 (rechazo por cancelación tardía con menos de 1 hora de anticipación).
- [x] Escribir prueba para CA-08 (rechazo cuando otro estudiante intenta cancelar).
- [x] Escribir prueba para CA-09 (rechazo cuando la reserva no existe).

## Implementación (`src/main/java/reservas/ServicioReservas.java`)
- [x] Implementar `cancelar(int idReserva, String estudiante, LocalDateTime ahora)` validando existencia (CA-09).
- [x] Validar que solo quien hizo la reserva pueda cancelarla (CA-08).
- [x] Validar anticipación mínima de 1 hora sin usar `LocalDateTime.now()` (CA-07).
- [x] Eliminar la reserva activa para liberar el laboratorio y el límite del estudiante (CA-06).

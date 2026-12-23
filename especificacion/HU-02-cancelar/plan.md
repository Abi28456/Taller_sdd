# Plan técnico · HU-02

## Decisiones

- Método nuevo en `ServicioReservas`: `public void cancelar(int idReserva, String estudiante, LocalDateTime ahora)`.
- Cómo se obtiene la hora actual (ver principio 6 de la constitución): se recibe en el parámetro `ahora`; la lógica nunca llama a `LocalDateTime.now()`, para que las pruebas puedan fijar la hora.
- Qué excepción se lanza en cada criterio de rechazo (siguiendo el criterio de HU-01):
  - **CA-09 (reserva inexistente):** dato inválido → `IllegalArgumentException` con el mensaje definido en `spec.md`.
  - **CA-08 (otro estudiante intenta cancelar):** conflicto con el estado de la reserva → `IllegalStateException` con el mensaje definido en `spec.md`.
  - **CA-07 (menos de 1 hora de anticipación):** conflicto con el estado/regla de tiempo → `IllegalStateException` con el mensaje definido en `spec.md`.
- Cancelación válida (**CA-06**): se permite si falta al menos 1 hora para el inicio (`ahora.equals(inicio.minusHours(1))` sí se permite; `ahora.isAfter(inicio.minusHours(1))` se rechaza) y se elimina la reserva de la lista en memoria para liberar el laboratorio y descontarla del límite del estudiante.
- Constante `MIN_HORAS_ANTICIPACION_CANCELACION = 1` para no repetir el número en el código.

## Pruebas

- Archivo de pruebas: `src/test/java/reservas/CancelarTest.java`, una prueba por criterio de CA-06 a CA-09 (en CA-06 se valida también el límite exacto de 1 hora antes, la liberación del laboratorio y el límite del estudiante).

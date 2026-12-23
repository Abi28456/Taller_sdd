# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar una reserva que ya hice **para** liberar el laboratorio cuando no pueda asistir.

## Criterios de aceptación

- **CA-06 · Cancelación válida.** Dado un estudiante que tiene una reserva activa, cuando la cancela a tiempo, entonces la reserva queda cancelada.
  - [NECESITA ACLARACIÓN: ¿Con cuánta anticipación mínima se puede cancelar? ¿Exactamente en el límite sí se permite?]
  - [NECESITA ACLARACIÓN: Después de cancelar, ¿qué pasa con el laboratorio y con el límite de reservas del estudiante?]
- **CA-07 · Cancelación tardía.** Dado un estudiante con una reserva próxima a iniciar, cuando intenta cancelarla sin la anticipación mínima, entonces el sistema la rechaza.
  - [NECESITA ACLARACIÓN: ¿Cuál es el mensaje exacto de error para la cancelación tardía?]
- **CA-08 · Reserva de otro estudiante.** Dado una reserva hecha por un estudiante, cuando otro estudiante intenta cancelarla, entonces el sistema la rechaza.
  - [NECESITA ACLARACIÓN: ¿Puede un estudiante cancelar la reserva de otro? ¿Cuál es el mensaje exacto?]
- **CA-09 · Reserva inexistente.** Dado un identificador que no corresponde a ninguna reserva registrada, cuando se intenta cancelar, entonces el sistema la rechaza.
  - [NECESITA ACLARACIÓN: ¿Cuál es el mensaje exacto para la reserva inexistente?]

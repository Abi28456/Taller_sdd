# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar una reserva que ya hice **para** liberar el laboratorio cuando no pueda asistir.

## Criterios de aceptación

- **CA-06 · Cancelación válida.** Dado un estudiante que tiene una reserva activa, cuando la cancela con al menos 1 hora de anticipación respecto al inicio (exactamente 1 hora antes sí se permite), entonces la reserva queda cancelada, el laboratorio queda libre en ese horario y la reserva deja de contar para el límite del estudiante.
- **CA-07 · Cancelación tardía.** Dado un estudiante que tiene una reserva activa, cuando intenta cancelarla con menos de 1 hora de anticipación respecto al inicio, entonces el sistema la rechaza con el mensaje «Solo se puede cancelar con al menos 1 hora de anticipación».
- **CA-08 · Reserva de otro estudiante.** Dado una reserva hecha por un estudiante, cuando otro estudiante intenta cancelarla, entonces el sistema la rechaza con el mensaje «Solo quien hizo la reserva puede cancelarla».
- **CA-09 · Reserva inexistente.** Dado un identificador de reserva que no existe (o ya fue cancelado), cuando un estudiante intenta cancelar esa reserva, entonces el sistema la rechaza con el mensaje «La reserva no existe».

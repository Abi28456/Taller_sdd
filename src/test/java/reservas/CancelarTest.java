package reservas;

import java.time.LocalDateTime;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

public class CancelarTest {

    private ServicioReservas servicio;
    private final LocalDateTime jueves9am = LocalDateTime.of(2026, 12, 10, 9, 0);

    @Before
    public void preparar() {
        servicio = new ServicioReservas();
    }

    @Test
    public void cancelacionConUnaHoraExactaLiberaLaboratorioYLimite() {
        // Verifica: CA-06
        Reserva r1 = servicio.reservar("ana", "LAB-1", jueves9am, 1);
        servicio.reservar("ana", "LAB-2", jueves9am, 1);

        servicio.cancelar(r1.getId(), "ana", jueves9am.minusHours(1));

        assertNull(servicio.buscar(r1.getId()));
        assertTrue(servicio.estaLibre("LAB-1", jueves9am, jueves9am.plusHours(1)));
        assertEquals(1, servicio.reservasDe("ana").size());
        Reserva nueva = servicio.reservar("ana", "LAB-3", jueves9am, 1);
        assertNotNull(nueva);
        assertEquals(2, servicio.reservasDe("ana").size());
    }

    @Test
    public void cancelacionConMasDeUnaHoraPermiteReservarElMismoHorario() {
        // Verifica: CA-06
        Reserva r = servicio.reservar("ana", "LAB-1", jueves9am, 2);

        servicio.cancelar(r.getId(), "ana", jueves9am.minusHours(2));

        assertNull(servicio.buscar(r.getId()));
        assertTrue(servicio.estaLibre("LAB-1", jueves9am, jueves9am.plusHours(2)));
        assertNotNull(servicio.reservar("luis", "LAB-1", jueves9am, 2));
    }

    @Test
    public void cancelacionConMenosDeUnaHoraSeRechaza() {
        // Verifica: CA-07
        Reserva r = servicio.reservar("ana", "LAB-1", jueves9am, 1);
        LocalDateTime cincuentaYNueveMinAntes = jueves9am.minusMinutes(59);

        IllegalStateException e = assertThrows(IllegalStateException.class,
                () -> servicio.cancelar(r.getId(), "ana", cincuentaYNueveMinAntes));

        assertEquals("Solo se puede cancelar con al menos 1 hora de anticipación", e.getMessage());
        assertNotNull(servicio.buscar(r.getId()));
    }

    @Test
    public void cancelarReservaDeOtroEstudianteSeRechaza() {
        // Verifica: CA-08
        Reserva r = servicio.reservar("ana", "LAB-1", jueves9am, 1);

        IllegalStateException e = assertThrows(IllegalStateException.class,
                () -> servicio.cancelar(r.getId(), "luis", jueves9am.minusHours(2)));

        assertEquals("Solo quien hizo la reserva puede cancelarla", e.getMessage());
        assertNotNull(servicio.buscar(r.getId()));
    }

    @Test
    public void cancelarReservaInexistenteSeRechaza() {
        // Verifica: CA-09
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> servicio.cancelar(999, "ana", jueves9am.minusHours(2)));

        assertEquals("La reserva no existe", e.getMessage());
    }

    @Test
    public void cancelarReservaYaCanceladaSeRechaza() {
        // Verifica: CA-09
        Reserva r = servicio.reservar("ana", "LAB-1", jueves9am, 1);
        servicio.cancelar(r.getId(), "ana", jueves9am.minusHours(2));

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> servicio.cancelar(r.getId(), "ana", jueves9am.minusHours(2)));

        assertEquals("La reserva no existe", e.getMessage());
    }
}

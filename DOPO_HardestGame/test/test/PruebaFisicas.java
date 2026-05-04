package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import dominio.Jugador;
import dominio.EnemigoBasico;
import dominio.Nivel;

/**
 * Pruebas unitarias para verificar la correcta integración y cálculos
 * del motor de colisiones y la lógica del dominio.
 */
public class PruebaFisicas {

    /**
     * Verifica que el contacto directo entre un jugador y un enemigo
     * registre adecuadamente una muerte en el contador del nivel.
     */
    @Test
    public void testColisionMuerte() {
        Nivel nivel = new Nivel();
        Jugador j = nivel.getJugador();
        
        EnemigoBasico e = new EnemigoBasico(j.getX(), j.getY(), 0, 0);
        nivel.getEnemigos().add(e);
        
        int muertesAntes = nivel.getMuertes();
        nivel.actualizarFisicas(); 
        
        assertEquals(muertesAntes + 1, nivel.getMuertes(), "El jugador debió sumar una muerte al tocar el enemigo azul.");
    }
}
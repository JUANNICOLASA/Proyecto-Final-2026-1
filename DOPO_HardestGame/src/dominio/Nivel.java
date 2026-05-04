package dominio;

import java.util.ArrayList;
import java.util.List;
import java.awt.Rectangle;

/**
 * Clase controladora que administra el estado general, los objetos y las reglas
 * de una partida en curso.
 */
public class Nivel {
    private Jugador jugador;
    private List<EnemigoBasico> enemigos;
    private List<Moneda> monedas;
    private int muertes;
    private int monedasTotales;
    private int monedasRecogidas;
    private boolean victoria;

    private Rectangle zonaInicio = new Rectangle(50, 250, 100, 100);
    private Rectangle zonaFin = new Rectangle(650, 250, 100, 100);

    /**
     * Constructor por defecto que inicializa el nivel configurando al jugador,
     * la lista de enemigos y las monedas dispuestas en el mapa.
     */
    public Nivel() {
        enemigos = new ArrayList<>();
        monedas = new ArrayList<>();
        muertes = 0;
        victoria = false;

        jugador = new Jugador(90, 290);
        
        enemigos.add(new EnemigoBasico(250, 150, 0, 4));
        enemigos.add(new EnemigoBasico(350, 450, 0, -4));
        enemigos.add(new EnemigoBasico(450, 150, 0, 4));
        enemigos.add(new EnemigoBasico(550, 450, 0, -4));

        monedas.add(new Moneda(300, 300));
        monedas.add(new Moneda(400, 300));
        monedas.add(new Moneda(500, 300));
        
        monedasTotales = monedas.size();
    }

    /**
     * Ejecuta un paso lógico de actualización para todas las entidades móviles
     * y procede a verificar las colisiones.
     */
    public void actualizarFisicas() {
        if(victoria) return;

        jugador.mover();
        for (EnemigoBasico e : enemigos) {
            e.mover();
        }
        verificarColisiones();
    }

    /**
     * Comprueba las intersecciones entre el jugador y los demás elementos (enemigos, monedas).
     * Administra las muertes, el reinicio de estado y la condición de victoria.
     */
    private void verificarColisiones() {
        for (EnemigoBasico e : enemigos) {
            if (jugador.intersecaCon(e)) {
                jugador.morir();
                muertes++;
                jugador.respawn();
                reiniciarMonedas();
                return; 
            }
        }

        for (Moneda m : monedas) {
            if (!m.estaRecolectada() && jugador.intersecaCon(m)) {
                m.recoger();
                monedasRecogidas++;
            }
        }

        if (monedasRecogidas == monedasTotales && zonaFin.intersects(jugador.getHitbox())) {
            victoria = true;
        }
    }

    /**
     * Restablece el contador de monedas y restaura sus objetos en el escenario tras
     * la muerte del jugador.
     */
    private void reiniciarMonedas() {
        monedasRecogidas = 0;
        for (Moneda m : monedas) {
            m.recoger(); 
        }
        monedas.clear();
        monedas.add(new Moneda(300, 300));
        monedas.add(new Moneda(400, 300));
        monedas.add(new Moneda(500, 300));
    }

    /** @return El objeto Jugador actual. */
    public Jugador getJugador() { return jugador; }
    
    /** @return La lista de enemigos presentes en el nivel. */
    public List<EnemigoBasico> getEnemigos() { return enemigos; }
    
    /** @return La lista de monedas presentes en el nivel. */
    public List<Moneda> getMonedas() { return monedas; }
    
    /** @return La cantidad de muertes registradas en el nivel actual. */
    public int getMuertes() { return muertes; }
    
    /** @return true si el jugador ha cumplido las condiciones de victoria. */
    public boolean isVictoria() { return victoria; }
    
    /** @return El rectángulo delimitador de la zona segura inicial. */
    public Rectangle getZonaInicio() { return zonaInicio; }
    
    /** @return El rectángulo delimitador de la zona de meta. */
    public Rectangle getZonaFin() { return zonaFin; }
}
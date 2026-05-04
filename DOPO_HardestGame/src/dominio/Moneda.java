package dominio;

/**
 * Representa un objeto recolectable dentro del nivel.
 */
public class Moneda extends Entidad {
    private boolean recolectada;

    /**
     * Crea una nueva moneda en las coordenadas dadas.
     *
     * @param posX posición X de la moneda.
     * @param posY posición Y de la moneda.
     */
    public Moneda(double posX, double posY) {
        super(posX, posY, 15, 15);
        this.recolectada = false;
    }

    /**
     * Marca la moneda como recolectada por el jugador.
     */
    public void recoger() { this.recolectada = true; }

    /**
     * Verifica si la moneda ya ha sido tomada.
     *
     * @return true si fue recolectada,false si aún está disponible.
     */
    public boolean estaRecolectada() { return recolectada; }
}
package dominio;

import java.awt.Rectangle;

/**
 * Clase base abstracta para todos los elementos físicos del juego.
 * Define la posición, dimensiones y la lógica básica de colisiones.
 */
public abstract class Entidad {
    protected double posX;
    protected double posY;
    protected int ancho;
    protected int alto;

    /**
     * Constructor base para inicializar una entidad física.
     *
     * @param posX  la posición en el eje X.
     * @param posY  la posición en el eje Y.
     * @param ancho el ancho de la entidad en píxeles.
     * @param alto  el alto de la entidad en píxeles.
     */
    public Entidad(double posX, double posY, int ancho, int alto) {
        this.posX = posX;
        this.posY = posY;
        this.ancho = ancho;
        this.alto = alto;
    }

    /**
     * Obtiene el área delimitadora (caja de colisión) de la entidad.
     *
     * @return un objeto que representa el área ocupada por la entidad.
     */
    public Rectangle getHitbox() {
        return new Rectangle((int)posX, (int)posY, ancho, alto);
    }

    /**
     * Verifica si esta entidad está colisionando con otra.
     *
     * @param otra la entidad con la cual se va a comprobar la colisión.
     * @return true si las cajas de colisión se superponen, false en caso contrario.
     */
    public boolean intersecaCon(Entidad otra) {
        return this.getHitbox().intersects(otra.getHitbox());
    }

    /**
     * Obtiene la coordenada X truncada a entero.
     *
     * @return la posición actual en el eje X.
     */
    public int getX() { return (int) posX; }

    /**
     * Obtiene la coordenada Y truncada a entero.
     *
     * @return la posición actual en el eje Y.
     */
    public int getY() { return (int) posY; }
}
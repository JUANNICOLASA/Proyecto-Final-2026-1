package dominio;

/**
 * Clase abstracta que representa entidades capaces de desplazarse en el escenario.
 * Extiende de Entidad añadiendo vectores de velocidad.
 */
public abstract class EntidadMovil extends Entidad {
    protected double velocidadX;
    protected double velocidadY;

    /**
     * Constructor base para entidades con capacidad de movimiento.
     *
     * @param posX  la posición inicial en el eje X.
     * @param posY  la posición inicial en el eje Y.
     * @param ancho el ancho de la entidad.
     * @param alto  el alto de la entidad.
     */
    public EntidadMovil(double posX, double posY, int ancho, int alto) {
        super(posX, posY, ancho, alto);
        this.velocidadX = 0;
        this.velocidadY = 0;
    }

    /**
     * Define el comportamiento de movimiento de la entidad.
     * Debe ser implementado por las subclases concretas.
     */
    public abstract void mover();
}
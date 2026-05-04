package dominio;

/**
 * Representa al jugador principal controlado por el usuario.
 */
public class Jugador extends EntidadMovil {
    private boolean estaVivo;
    private double posInicialX;
    private double posInicialY;
    private static final double VELOCIDAD_BASE = 3.0;

    /**
     * Crea un nuevo jugador en las coordenadas especificadas.
     *
     * @param startX la coordenada de aparición inicial en X.
     * @param startY la coordenada de aparición inicial en Y.
     */
    public Jugador(double startX, double startY) {
        super(startX, startY, 20, 20);
        this.posInicialX = startX;
        this.posInicialY = startY;
        this.estaVivo = true;
    }

    /**
     * Establece el vector de dirección del jugador, multiplicándolo por la velocidad base.
     *
     * @param dx dirección en el eje X (-1, 0, o 1).
     * @param dy dirección en el eje Y (-1, 0, o 1).
     */
    public void setDireccion(int dx, int dy) {
        this.velocidadX = dx * VELOCIDAD_BASE;
        this.velocidadY = dy * VELOCIDAD_BASE;
    }

    /**
     * Actualiza la posición del jugador en base a su velocidad actual.
     * Aplica restricciones para evitar que el jugador salga de los límites de la pantalla.
     */
    @Override
    public void mover() {
        if (!estaVivo) return;
        this.posX += velocidadX;
        this.posY += velocidadY;
        
        if(this.posX < 0) this.posX = 0;
        if(this.posX > 760) this.posX = 760;
        if(this.posY < 0) this.posY = 0;
        if(this.posY > 540) this.posY = 540;
    }

    /**
     * Cambia el estado del jugador a inactivo, simulando su muerte.
     */
    public void morir() { this.estaVivo = false; }
    
    /**
     * Restaura al jugador a su posición de inicio y cambia su estado a vivo.
     */
    public void respawn() {
        this.posX = posInicialX;
        this.posY = posInicialY;
        this.estaVivo = true;
    }
}
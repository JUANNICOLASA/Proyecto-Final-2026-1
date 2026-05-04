package dominio;

/**
 * Representa un enemigo básico dentro del juego.
 * Se mueve en línea recta y rebota al alcanzar los límites predefinidos.
 */
public class EnemigoBasico extends EntidadMovil {

    /**
     * Crea una nueva instancia de un enemigo básico.
     *
     * @param posX la posición inicial en el eje X.
     * @param posY la posición inicial en el eje Y.
     * @param velX la velocidad de movimiento horizontal.
     * @param velY la velocidad de movimiento vertical.
     */
    public EnemigoBasico(double posX, double posY, double velX, double velY) {
        super(posX, posY, 15, 15);
        this.velocidadX = velX;
        this.velocidadY = velY;
    }

    /**
     * Actualiza la posición del enemigo sumando sus velocidades.
     * Invierte la velocidad si la entidad alcanza los límites del área de juego.
     */
    @Override
    public void mover() {
        this.posX += velocidadX;
        this.posY += velocidadY;
        
        if (this.posX <= 150 || this.posX >= 635) velocidadX *= -1;
        if (this.posY <= 100 || this.posY >= 485) velocidadY *= -1;
    }
}
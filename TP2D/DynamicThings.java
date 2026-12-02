package TP2D;
//Cette classe sert pour les élements qui se déplacent, ils héritent de la classe animatedthings et ils ont en plus une vitesse.
public class DynamicThings extends AnimatedThings{
    private double speedX;
    private double speedY;

    public DynamicThings(int height, int width, int x, int y, double speedX, double speedY){
        //On appelle le constructeur de la classe mere animatedthings, s'ensuit une chaine DynamicThings -> AnimatedThings -> SolidThings -> Things, pour que les attributs de toutes les classes soient remplis.
        super(height, width, x, y);
        this.speedX = speedX;
        this.speedY = speedY;
    }
}
package tp2;
//Cette classe sert pour les élements qui se déplacent, ils héritent de la classe animatedthings et ils ont en plus une vitesse.
import java.awt.Image;

public class DynamicThings extends AnimatedThings{
    private double speedX;
    private double speedY;

    public DynamicThings(int height, int width, int x, int y, double speedX, double speedY){
        //On appelle le constructeur de la classe mere animatedthings, s'ensuit une chaine DynamicThings -> AnimatedThings -> SolidThings -> Things, pour que les attributs de toutes les classes soient remplis.
        super(height, width, x, y);
        this.speedX = speedX;
        this.speedY = speedY;


    }
    public DynamicsThings(int x, int y, Image image){
        super(x, y, image);
        this.speedX = 0;
        this.speedY = 0;
    }
    public void moveIfPossible(double dx, double dy, Dungeon dungeon){
    HitBox futureHitBox = new HitBox(height, width, x + dx, y + dy, "future HitBox");
    for (Things element : dungeon.getRenderList()){
        if(element instanceof SolidThings){
            SolidThings solide = (solidThings) element;
            if(futureHitBox.intersect(solide.getHitBox())){
                return;
            }
        }    
    }
    x = (int) (x + dx);
    y = (int) (y + dy);
    getHitBox().setPosition(x, y);
    }
}
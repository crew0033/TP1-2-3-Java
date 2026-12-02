package tp2;

//la classe public est notre plan de fabrication ou il y aura les attributs(donnees) et les actions(les methodes)
//public veut dire que c'est accessible de partout, toute les classes peuvent l'utiliser
public class HitBox{
	private double height;
	private double width;
	private String name;
	private double x;
	private double y;
	//private veut dire seulement accessible à partir de sa propre classe, nul par ailleurs
	
	//c'est le constructeur,on creait l'objet et donne une valeur à ses attributs, public pour que les autres classes puissent creer des hitbox
	public HitBox(double height, double width, double x, double y, String name){
		this.height = height;
		this.width = width;
		this.x = x;
		this.y = y;
		this.name = name;		
		}
	public double getX(){return x;}	
	public double getY() {return y;}
    public String getName() {return name;}
	public void setPosition(double x, double y){
		this.x = x;
		this.y = y;
	}
	//c'est ce que on nous a donné dans l'enoncé, on verifie si un objet est par dessus un autre
	public boolean intersect(HitBox anotherHitBox){
		boolean xOverleap; //vrai ou faux
		if (this.x <= anotherHitBox.x){ //determiner le rectangle le plus à gauche, on verifie s'il y a une chevauchement
				double distanceX = anotherHitBox.x - this.x; // la distance c'est l'ecart entre le debut de A et le debut de B ex: x = 10 et b = 5 (5-0=5)
				xOverleap= this.width > distanceX; //x(largeur = 10) superieur à la distance si... alors...(vrai ou faux) 
			}else{
				double distanceX = this.x - anotherHitBox.x;
				xOverleap = anotherHitBox.width > distanceX;
			}
		boolean yOverleap;
		if (this.y <= anotherHitBox.y){
				double distanceY = anotherHitBox.y - this.y;
				yOverleap= this.height > distanceY;
			}else{
				double distanceY = this.y - anotherHitBox.y;
				yOverleap = anotherHitBox.height > distanceY;
			}
				return xOverleap && yOverleap;
		}
	}
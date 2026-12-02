package TP2D;

public class TileManager{
	private final int height; //l'attribut recoit sa valeur une seule fois, puis ne peut plus jamais etre modifié
	private final int width;
	
	public TileManager(int height, int width){
		this.height = height;
		this.width = width;
	}
	public int getHeight(){return height;} //le getter permet aux autres classes puissent la lire sans pouvoir la modifier
	public int getWidth(){return width;}
}
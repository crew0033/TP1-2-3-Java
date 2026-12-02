package TP2D;
import java.util.ArrayList;

public class Dungeon{
	private final int height;
	private final int width;
	private TileManager tileManager; // chaque donjon possede un tileManager pour avoir ses dimensions et pour savoir ou se trouve le hero
	private char[][] map;
	private ArrayList<Things> things = new ArrayList<>();

	public Dungeon(int height, int width, TileManager tileManager){
		this.height = height;
		this.width = width;
		this.map = new char [height][width];//permet de cree la grille sans elle map = 0
			for(int i = 0; i<height; i++){
				for(int j = 0;j<width;j++){
					if(i==0||i==height-1 || j==0||j==width-1){ //haut bas gauche droite renvoi "M" lorsque une des condition est vrai
						map[i][j] = 'W';
							}else{
								map[i][j] = ' ';
					}
				}
			}
		this.tileManager = tileManager;	//on garde le tileManagerdans le donjon pour pouvoir l'utiliser plus tard
		}
	public int getWidth(){return width;}
	public int getHeight(){return height;}
	public ArrayList<Things> getThings(){return things;}
	
	public void displayDungeonInConsole(HitBox hero){ //c'est la methode qui affiche le donjon dans la console, avec un H à la position du hero
		int heroCol = (int) hero.getX() / tileManager.getWidth();
		int heroLine = (int) hero.getY() / tileManager.getHeight();//pour avoir la position du hero
		
		for(int i = 0; i<height;i++){
			for(int j = 0; j<width; j++){
				if(i==heroLine && j==heroCol){
					System.out.print('H');
						}else{
							System.out.print(map[i][j]);
				}		
			}
		System.out.println();	
		}
	}
	
	public void fillThingsArray(){
		things.clear();
		int tileWidth = tileManager.getWidth();
		int tileHeight = tileManager.getHeight();
		for(int i = 0; i<height; i++){
			for(int j = 0; j<width;j++){
				int x = j * tileWidth;
				int y = i * tileHeight;
				if (map[i][j] == ' '){
					things.add(new Things(tileHeight, tileWidth, x, y));
				}else if(map[i][j] == 'W'){
					things.add(new SolidThings(tileHeight, tileWidth, x, y));
				}
			}
		}
	}			
}
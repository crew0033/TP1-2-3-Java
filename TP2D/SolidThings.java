package TP2D;
//cette classe modelise les éléments  qui ont une consistance (coffre, mur etc...)
//Solithings récupere automatiquement les attributs de la classe Things, puis y ajoute sa propre HitBox
//le principe de l'heritage c'est qu'une classe fille peut recuperer toout de la classe Mere et y ajoute de nouvelle chose.
public class SolidThings extends Things{
    private HitBox hitbox;

    public SolidThings(int height, int width, int x, int y){
        super(height, width, x,y);
        // ici on appelle le constructeur de la classe Things pour qu'il remplisse les attributs hérités.
        //SolidsThings dit à Things de s'occuper de la possition et de la taille et SolidThings s'occuppe de la hitbox.
        this.hitbox = new HitBox(height, width, x,y, "solid");
        //au donne à l'element crée sa HitBox, de la meme taille et meme position
    }
}
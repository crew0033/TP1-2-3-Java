package TP2D;
//la classe Things, ce sont les elements du décor que l'on traverse, comme le sol, ils ont juste une position et une taille.
public class Things {
    protected int height, width;
    protected int x, y;

    public Things(int heigth, int width, int x, int y){
        this.height = heigth;
        this.width = width;
        this.x = x;
        this.y = y;
    }
}
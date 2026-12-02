package TP2D;

public class Test {
    public static void main(String[] args) {
        HitBox a = new HitBox(10, 10, 0, 0, "A");
        HitBox b = new HitBox(10, 10, 5, 5, "B");
        HitBox c = new HitBox(10, 10, 50, 50, "C");

        System.out.println(a.intersect(b)); //true
        System.out.println(a.intersect(c)); //false

        TileManager carree = new TileManager(32, 32);
        System.out.println(carree.getHeight()); // 32
        System.out.println(carree.getWidth());  // 32

        Dungeon donjon = new Dungeon(5,7,carree);
        HitBox hero = new HitBox(32, 32, 64, 64, "hero");
        donjon.displayDungeonInConsole(hero);
        donjon.fillThingsArray();
        System.out.println(donjon.getThings().size()); // 35

        Things sol = new Things(32,32,0,0);
        SolidThings mur = new SolidThings(32, 32, 32, 0);
        AnimatedThings torche = new AnimatedThings(32,32,64,0);
        DynamicThings heros = new DynamicThings(32,32,64,64,1,0);
    }
}
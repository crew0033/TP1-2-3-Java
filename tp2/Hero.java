package tp2;

import tp1.DynamicThings;
import tp1.TileManager;

public final class Hero extends DynamicThings{
    private static Hero instance = null;
    private Hero(){
        super(64,64,new TileManager(32,32).getTile(1, 1));
    }

    public static Hero getIntance(){
        if (instance == null){
            instance = new Hero();
        }
        return instance;
    }
}

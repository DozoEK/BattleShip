package Battleship;

import java.util.Random;

//CLASS
public class Ship {
    int[] placement;
    boolean Issunk =  false;
    boolean Ishit =  false;

    private Random rand = new Random();
    int ShipStart = (int)(Math.random() * 7);


    //Konstruktør
    public void Ship(int[] placement, boolean Issunk, boolean Ishit) {
        this.placement = placement;
        this.Issunk = Issunk;
        this.Ishit = Ishit;

    }
public void SetLocation(Ship Ship1){



    }
     @Override public void CheckHit();

    public void Issunk() {

    }
}



package Heranca;

public class Mago extends Personagem{
    private int nome;

    public void boladeFogo(){
        mana = mana - 10;
        System.out.println("Lancar bola de fogo");
    }
}

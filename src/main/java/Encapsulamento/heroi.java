package Encapsulamento;

public class heroi {
    private int vida = 100;

    public void tomardano(int dano) {
           if ( dano > 0){ //valor atual vida = 100
               vida = vida - dano; //dano atual = 10
           }                       //vida = 100 - 10
           if (vida < 0) {
               vida = 0;
               System.out.println("Heroi morreu.");
           }
    }

    public int imprimevida() {
        return vida;
    }

}

package Encapsulamento;

public class maim {
    static void main(String[] args) {
        heroi heroi = new heroi();
        System.out.println("Vida do heroi: " + heroi.imprimevida());
        heroi.tomardano(10);

                System.out.println("Vida do heroi: " + heroi.imprimevida());

    }
}

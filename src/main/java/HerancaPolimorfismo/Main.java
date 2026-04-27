package HerancaPolimorfismo;

public class Main {
   public static void main(String[] args) {
         Guerreiro guerreiro = new Guerreiro("Davi", 10,  99.99);
         Mago mago = new Mago("Marlin", 10, 50);

         guerreiro.exibirDados();
         guerreiro.andar();
         guerreiro.atacar();

       System.out.println();
         mago.exibirDados();
         mago.andar();
         mago.atacar();
    }


}

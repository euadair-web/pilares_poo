package HerancaPolimorfismo;

public class Guerreiro extends Personagem {
    private double forca;

    public Guerreiro(String nome, int nivel, double forca) {
        super(nome, nivel);
        this.forca = forca;

    }

    @Override
    public void atacar()  {
        System.out.println("Ataque com: " + forca + " de força");
    }

            public void exibirDados() {
                System.out.println("Nome: " + this.getNome() + ", nivel: " + this.getNivel() + ", forca: " + this.forca);

            }


    public String getnome(){
        return this.getNome();
    }

    public int getNivel() {
        return this.nivel;
    }

}

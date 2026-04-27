package HerancaPolimorfismo;

public class Mago extends Personagem{
    private int mana;

    public Mago(String nome, int nivel, int mana){
        super(nome, nivel);
        this.mana = mana;
    }

    @Override
    public void atacar(){
        mana = mana - 10;
        System.out.println("Lancar bola de fogo");
        System.out.println("Mana: " + mana);
    }

    public void exibirDados(){
        System.out.println("Nome: " + this.getNome() + ", nivel: " + this.getNivel() + ", forca: " + this.mana);

    }

    }

package HerancaPolimorfismo;

public abstract class Personagem {

    protected String nome;
    protected int nivel;

    public Personagem(String nome, int nivel) {
        this.nome = nome;
        this.nivel = nivel;
    }

    public abstract void atacar();

    public void andar(){
       System.out.println(nome + " andando...");
    }

    public String getNome() {
        return this.nome;
    }

    public int getNivel() {
        return this.nivel;
    }


}
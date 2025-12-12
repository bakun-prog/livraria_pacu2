package Grafipel_do_pacu;

public class Pessoa {
    //ATRIBUTOS
    private String nome;
    private int idade;
    private String sexo;


    //METODO PERSONALIZADO
    public void fazerAniversario() {
        this.idade++;
    }


    //METODO CONSTRUTOR
    public Pessoa(String nome, String sexo, int idade) {
        this.nome = nome;
        this.sexo = sexo;
        this.idade = idade;
    }


    //METODOS ESPECIAIS: GETTERS E SETTERS


    public String getNome() {
        return nome;
    }


    public void setNome(String nome) {
        this.nome = nome;
    }


    public int getIdade() {
        return idade;
    }


    public void setIdade(int idade) {
        this.idade = idade;
    }


    public String getSexo() {
        return sexo;
    }


    public void setSexo(String sexo) {
        this.sexo = sexo;
    }
}

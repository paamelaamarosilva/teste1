package amaro.br.teste;

public class Pessoa {
    private final String nome;
    private final String sex;

    public Pessoa(String nome, String sex) {
        this.nome = nome;
        this.sex = sex;
    }

    public String getNome() {
        return nome;
    }

    public String getSex() {
        return sex;
    }

    @Override
    public String toString() {
        return nome + " - " + sex;
    }
}
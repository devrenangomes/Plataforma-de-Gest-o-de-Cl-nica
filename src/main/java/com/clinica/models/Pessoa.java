package main.java.com.clinica.models;

public class Pessoa {
    private String nome;
    private String cpf;
    private int idade;
    private int contato;

    public Pessoa(String nome, String cpf, int idade, int contato) {
        this.nome = nome;
        this.cpf = cpf;
        this.idade = idade;
        this.contato = contato;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public int getContato() {
        return contato;
    }

    public void setContato(int contato) {
        this.contato = contato;
    }

}

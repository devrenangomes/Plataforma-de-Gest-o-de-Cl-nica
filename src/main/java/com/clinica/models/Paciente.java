package main.java.com.clinica.models;

import main.java.com.clinica.models.enums.Prioridade;

import java.util.ArrayList;

public class Paciente extends Pessoa {
    private boolean convenio;
    Prioridade prioridade;
    ArrayList<String> historico = new ArrayList<>();

    public Paciente(String nome, String cpf, int idade, int contato, boolean convenio, Prioridade prioridade, ArrayList<String> historico) {
        super(nome, cpf, idade, contato);
        this.convenio = convenio;
        this.prioridade = prioridade;
        this.historico = historico;
    }

    public boolean isConvenio() {
        return convenio;
    }

    public void setConvenio(boolean convenio) {
        this.convenio = convenio;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(Prioridade prioridade) {
        this.prioridade = prioridade;
    }

    public ArrayList<String> getHistorico() {
        return historico;
    }

    public void setHistorico(ArrayList<String> historico) {
        this.historico = historico;
    }

}

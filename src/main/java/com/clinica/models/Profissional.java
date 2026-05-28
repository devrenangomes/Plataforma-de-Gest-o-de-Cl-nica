package main.java.com.clinica.models;

import java.util.ArrayList;
import java.time.LocalDateTime;
import main.java.com.clinica.models.enums.Especialidade;

public class Profissional extends Pessoa {
    Especialidade especialidade;
    Double valor_consulta;
    ArrayList<LocalDateTime> horarios_disponiveis = new ArrayList<>();
    int duracao_atendimento = 30;

    public Profissional(String nome, String cpf, int idade, int contato, Especialidade especialidade,
            Double valor_consulta, ArrayList<LocalDateTime> horarios_disponiveis, int duracao_atendimento) {
        super(nome, cpf, idade, contato);
        this.especialidade = especialidade;
        this.valor_consulta = valor_consulta;
        this.horarios_disponiveis = horarios_disponiveis;
        this.duracao_atendimento = duracao_atendimento;
    }

    public Especialidade getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(Especialidade especialidade) {
        this.especialidade = especialidade;
    }

    public Double getValor_consulta() {
        return valor_consulta;
    }

    public void setValor_consulta(Double valor_consulta) {
        this.valor_consulta = valor_consulta;
    }

    public ArrayList<LocalDateTime> getHorarios_disponiveis() {
        return horarios_disponiveis;
    }

    public void setHorarios_disponiveis(ArrayList<LocalDateTime> horarios_disponiveis) {
        this.horarios_disponiveis = horarios_disponiveis;
    }

    public int getDuracao_atendimento() {
        return duracao_atendimento;
    }

    public void setDuracao_atendimento(int duracao_atendimento) {
        this.duracao_atendimento = duracao_atendimento;
    }

}
